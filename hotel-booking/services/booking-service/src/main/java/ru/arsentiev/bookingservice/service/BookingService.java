package ru.arsentiev.bookingservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.arsentiev.bookingservice.dto.ReservationRequestDto;
import ru.arsentiev.bookingservice.dto.ReservationResponseDto;
import ru.arsentiev.bookingservice.exception.ReservationLockConflictException;
import ru.arsentiev.bookingservice.mapper.ReservationLockMapper;
import ru.arsentiev.bookingservice.mapper.ReservationMapper;
import ru.arsentiev.bookingservice.mapper.ReservationResponseMapper;
import ru.arsentiev.bookingservice.model.*;
import ru.arsentiev.bookingservice.repository.*;
import ru.arsentiev.bookingservice.repository.dto.AvailabilityInfo;
import ru.arsentiev.dto.PaymentRequestEventDto;
import ru.arsentiev.dto.RoomTypeAvailabilityEvent;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Сервис для обработки запросов на бронирование.
 * <p>
 * Обеспечивает идемпотентность, блокировку идентичного бронирования для того же пользователя
 * на некоторое время, проверку и списание доступности, создание бронирования
 * и публикацию соответствующих событий в outbox.
 * </p>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BookingService {
    private static final int LOCK_TTL_MINUTES = 10;

    private final ReservationLockRepository lockRepository;
    private final RoomTypeAvailabilityRepository availabilityRepository;
    private final ReservationRepository reservationRepository;
    private final BookingTypeRepository bookingTypeRepository;
    private final PaymentTypeRepository paymentTypeRepository;
    private final OutboxEventRepository outboxEventRepository;

    private final ReservationLockMapper reservationLockMapper;
    private final ReservationMapper reservationMapper;
    private final ReservationResponseMapper reservationResponseMapper;
    private final ObjectMapper objectMapper;

    /**
     * Создает бронирование или возвращает существующее по idempotencyKey.
     * <p>
     * Выполняет следующие шаги:
     * <ol>
     *   <li>Проверка идемпотентности</li>
     *   <li>Создание и сохранение временной блокировки</li>
     *   <li>Списание доступности номеров</li>
     *   <li>Подготовка сущностей бронирования</li>
     *   <li>Сохранение бронирования</li>
     *   <li>Публикация событий в outbox</li>
     * </ol>
     * </p>
     *
     * @param dto DTO запроса на бронирование
     * @return DTO созданного или ранее сохраненного бронирования
     * @throws JsonProcessingException при ошибке сериализации события
     */
    @Transactional
    public ReservationResponseDto book(ReservationRequestDto dto)
            throws JsonProcessingException {
        // Шаг 1: идемпотентность
        Optional<Reservation> existing =
                reservationRepository.findReservationByIdempotencyKey(
                        dto.getIdempotencyKey());
        if (existing.isPresent()) {
            return reservationResponseMapper.toDto(existing.get());
        }
        // Шаг 2: проверка дат
        validateBookingTime(dto);
        // Шаг 3: временная блокировка
        createTemporaryLock(dto);
        // Шаг 4: списание доступности
        List<AvailabilityInfo> availList = decrementAvailability(dto);
        // Шаг 5: загрузка справочных сущностей
        BookingType bookingType = fetchBookingType(dto.getBookingTypeId());
        PaymentType paymentType = fetchPaymentType(dto.getPaymentTypeId());
        // Шаг 6: расчет стоимости и статуса
        BigDecimal totalPrice = calculateTotalPrice(dto, availList.size());
        ReservationStatus status = determineStatus(paymentType);
        // Шаг 7: построение и сохранение брони
        Reservation reservation = reservationMapper.toReservation(dto,
                bookingType, paymentType, totalPrice, status);
        reservationRepository.save(reservation);
        // Шаг 8: публикация событий
        publishEvents(reservation, status, totalPrice, dto.getRoomTypeId(), availList);
        return reservationResponseMapper.toDto(reservation);
    }

    private void validateBookingTime(ReservationRequestDto dto) {
        LocalDate today = LocalDate.now();
        LocalDate start = dto.getStartDate();
        LocalDate end = dto.getEndDate();
        LocalTime now = LocalTime.now();

        boolean endAfterToday = end.isAfter(today);
        boolean startAfterToday = start.isAfter(today);
        boolean startTodayBeforeNoon = start.isEqual(today) && now.isBefore(LocalTime.NOON);

        if (!(endAfterToday && (startAfterToday || startTodayBeforeNoon))) {
            throw new IllegalArgumentException(
                    "Неверные даты бронирования: начало=" + start + ", конец=" + end + ". " +
                            "Бронирование возможно либо со следующего дня, " +
                            "либо сегодня до 12:00."
            );
        }
    }


    private void createTemporaryLock(ReservationRequestDto dto) {
        OffsetDateTime expiresAt = OffsetDateTime.now().plusMinutes(LOCK_TTL_MINUTES);
        try {
            lockRepository.save(reservationLockMapper.toReservationLock(dto, expiresAt));
        } catch (DataAccessException e) {
            String msg = String.format(
                    "Невозможно оформить бронь с %s по %s для типа номера %d: уже была попытка. " +
                            "Подождите %d мин и повторите.",
                    dto.getStartDate(), dto.getEndDate(), dto.getRoomTypeId(), LOCK_TTL_MINUTES);
            throw new ReservationLockConflictException(msg);
        }
    }

    private List<AvailabilityInfo> decrementAvailability(ReservationRequestDto dto) {
        long nights = dto.getEndDate().toEpochDay() - dto.getStartDate().toEpochDay();
        List<AvailabilityInfo> list = availabilityRepository.decrementAvailabilityReturning(
                dto.getRoomTypeId(), dto.getStartDate(), dto.getEndDate(), dto.getCountRooms());
        if (list.size() != nights) {
            throw new IllegalStateException("Недостаточно свободных номеров");
        }
        return list;
    }

    private BookingType fetchBookingType(Long id) {
        return bookingTypeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Некорректный bookingTypeId"));
    }

    private PaymentType fetchPaymentType(Long id) {
        return paymentTypeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Некорректный paymentTypeId"));
    }

    private BigDecimal calculateTotalPrice(ReservationRequestDto dto, long nights) {
        return dto.getPricePerDay()
                .multiply(BigDecimal.valueOf(nights))
                .multiply(BigDecimal.valueOf(dto.getCountRooms()));
    }

    private ReservationStatus determineStatus(PaymentType paymentType) {
        return paymentType.getTiming() == PaymentTiming.IMMEDIATE
                ? ReservationStatus.PENDING
                : ReservationStatus.CONFIRMED;
    }

    private void publishEvents(Reservation reservation,
                               ReservationStatus status,
                               BigDecimal totalPrice,
                               Long roomTypeId,
                               List<AvailabilityInfo> availList) throws JsonProcessingException {
        if (status == ReservationStatus.PENDING) {
            publishPaymentEvent(reservation.getId(), reservation.getUserId(), totalPrice);
        }
        publishAvailabilityEvents(roomTypeId, availList);
    }

    private void publishPaymentEvent(Long resId, UUID userId, BigDecimal amount) throws JsonProcessingException {
        PaymentRequestEventDto event = new PaymentRequestEventDto(UUID.randomUUID(), resId, userId, amount);
        outboxEventRepository.save(OutboxEvent.builder()
                .eventId(event.getEventId())
                .aggregateType("Reservation")
                .aggregateId(resId)
                .eventType("ReservationPaymentRequested")
                .payload(objectMapper.writeValueAsString(event))
                .published(false)
                .build());
    }

    private void publishAvailabilityEvents(Long roomTypeId,
                                           List<AvailabilityInfo> availList) throws JsonProcessingException {
        for (AvailabilityInfo ai : availList) {
            RoomTypeAvailabilityEvent evt = new RoomTypeAvailabilityEvent(
                    UUID.randomUUID(), roomTypeId, ai.getDate(), ai.getAvailableRooms());
            outboxEventRepository.save(OutboxEvent.builder()
                    .eventId(UUID.randomUUID())
                    .aggregateType("RoomTypeAvailability")
                    .aggregateId(roomTypeId)
                    .eventType("RoomTypeAvailabilityDecremented")
                    .payload(objectMapper.writeValueAsString(evt))
                    .published(false)
                    .build());
        }
    }
}