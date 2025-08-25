package ru.arsentiev.bookingservice.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.arsentiev.bookingservice.dto.ReservationCancelRequestDto;
import ru.arsentiev.bookingservice.model.*;
import ru.arsentiev.bookingservice.repository.ReservationRepository;
import ru.arsentiev.bookingservice.repository.RoomTypeAvailabilityRepository;
import ru.arsentiev.bookingservice.repository.OutboxEventRepository;
import ru.arsentiev.bookingservice.repository.dto.AvailabilityInfo;
import ru.arsentiev.dto.PaymentRefundEventDto;
import ru.arsentiev.dto.RoomTypeAvailabilityEvent;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * Сервис отмены бронирований:
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BookingCancellationService {
    private final ReservationRepository reservationRepository;
    private final RoomTypeAvailabilityRepository availabilityRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final ObjectMapper objectMapper;

    /**
     * Отменяет бронирование по запросу.
     * <p>Выполняет следующие шаги:</p>
     * <ol>
     *   <li>Загрузка и валидация статуса</li>
     *   <li>Возврат доступности номеров</li>
     *   <li>Публикация refund-события (если бронь была оплачена)</li>
     *   <li>Установка статуса CANCELLED</li>
     * </ol>
     *
     * @param request данные для отмены брони
     * @throws IllegalArgumentException при некорректном статусе или отсутствии брони
     * @throws JsonProcessingException  при ошибке сериализации события
     */
    @Transactional
    public void cancelReservation(ReservationCancelRequestDto request) throws JsonProcessingException {
        // 1) Загрузить бронь и проверить статус
        Reservation reservation = loadAndValidate(request.getReservationId());
        // 2) Вернуть забронированные номера в availability
        List<AvailabilityInfo> returned = returnAvailability(reservation);
        // 3) Отправить Incremented-события для availability
        publishAvailabilityEvents(reservation.getRoomTypeId(), returned);
        // 4) Если бронь была CONFIRMED — публикуем refund-событие
        publishRefundEventIfPaid(reservation, request.getUserId());
        // 5) Перевести бронь в статус CANCELLED
        reservation.setStatus(ReservationStatus.CANCELLED);
        reservationRepository.save(reservation);
    }


    /**
     * Загружает бронь и проверяет, что она не отменена/не подлежит отмене.
     */
    private Reservation loadAndValidate(Long reservationId) {
        Reservation res = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Бронирование с ID " + reservationId + " не найдено"));
        if (res.getStatus() == ReservationStatus.CANCELLED || res.getStatus() == ReservationStatus.EXPIRED) {
            throw new IllegalArgumentException("Бронь уже отменена или истекла");
        }
        if (res.getBookingType().getCode() == BookingTypeCode.NON_CANCELLABLE) {
            throw new IllegalArgumentException("Бронь с ID " + reservationId + " не подлежит отмене");
        }
        if (res.getStatus() == ReservationStatus.PENDING) {
            throw new IllegalArgumentException("Бронь с ID " + reservationId + "в данный момент не подлежит отмене");
        }
        return res;
    }

    /**
     * Увеличивает доступность номеров и возвращает обновлённые записи.
     */
    private List<AvailabilityInfo> returnAvailability(Reservation res) {
        return availabilityRepository.incrementAvailabilityReturning(
                res.getRoomTypeId(),
                res.getStartDate(),
                res.getEndDate(),
                res.getCountRooms()
        );
    }

    /**
     * Публикует в outbox событие ReservationRefundRequested если оплата была сразу
     */
    private void publishRefundEventIfPaid(Reservation res, UUID userId) throws JsonProcessingException {
        if (res.getPaymentType().getTiming() == PaymentTiming.ON_ARRIVAL) {
            return;
        }
        BigDecimal amount = res.getPriceTotal();
        PaymentRefundEventDto dto = new PaymentRefundEventDto(
                UUID.randomUUID(), res.getId(), userId, amount
        );
        OutboxEvent evt = OutboxEvent.builder()
                .eventId(dto.getEventId())
                .aggregateType("Reservation")
                .aggregateId(res.getId())
                .eventType("ReservationRefundRequested")
                .payload(objectMapper.writeValueAsString(dto))
                .published(false)
                .build();
        outboxEventRepository.save(evt);
    }

    /**
     * Публикует события об увеличении availability после отмены.
     */
    private void publishAvailabilityEvents(Long roomTypeId,
                                           List<AvailabilityInfo> availList) throws JsonProcessingException {
        for (AvailabilityInfo ai : availList) {
            RoomTypeAvailabilityEvent evt = new RoomTypeAvailabilityEvent(
                    UUID.randomUUID(),
                    roomTypeId,
                    ai.getDate(),
                    ai.getAvailableRooms()
            );
            outboxEventRepository.save(OutboxEvent.builder()
                    .eventId(UUID.randomUUID())
                    .aggregateType("RoomTypeAvailability")
                    .aggregateId(roomTypeId)
                    .eventType("RoomTypeAvailabilityIncremented")
                    .payload(objectMapper.writeValueAsString(evt))
                    .published(false)
                    .build());
        }
    }
}