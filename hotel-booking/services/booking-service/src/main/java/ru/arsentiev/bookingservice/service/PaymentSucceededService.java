package ru.arsentiev.bookingservice.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.arsentiev.bookingservice.model.ProcessedEvent;
import ru.arsentiev.bookingservice.repository.ProcessedEventRepository;
import ru.arsentiev.dto.PaymentSucceededEventDto;
import ru.arsentiev.bookingservice.model.Reservation;
import ru.arsentiev.bookingservice.model.ReservationStatus;
import ru.arsentiev.bookingservice.repository.ReservationRepository;

import java.time.OffsetDateTime;
import java.util.NoSuchElementException;

/**
 * Сервис обработки успешных платежей: по событию меняет статус брони на CONFIRMED.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentSucceededService {
    private final ReservationRepository reservationRepository;
    private final ProcessedEventRepository processedEventRepository;

    @Transactional
    public void confirmReservation(PaymentSucceededEventDto event) {
        log.info("Processing PaymentSucceededEvent: eventId={}, reservationId={}, userId={}",
                event.getEventId(), event.getReservationId(), event.getUserId());

        // Идемпотентная проверка: если уже обработано — выходим
        if (processedEventRepository.existsById(event.getEventId())) {
            log.warn("PaymentSucceededEvent {} уже обработан, пропускаем", event.getEventId());
            return;
        }

        // Получаем бронь или кидаем ошибку
        Reservation reservation = reservationRepository.findById(event.getReservationId())
                .orElseThrow(() -> {
                    log.error("Бронь с ID {} не найдена", event.getReservationId());
                    return new NoSuchElementException("Бронирование с ID " + event.getReservationId() + " не найдено");
                });
        log.debug("Найдена бронь ID={} со статусом {}", reservation.getId(), reservation.getStatus());

        // Обновляем статус
        reservation.setStatus(ReservationStatus.CONFIRMED);
        reservationRepository.save(reservation);
        log.info("Бронь ID={} переведена в статус CONFIRMED", reservation.getId());

        // Помечаем событие как обработанное
        ProcessedEvent processed = ProcessedEvent.builder()
                .eventId(event.getEventId())
                .processedAt(OffsetDateTime.now())
                .build();
        processedEventRepository.save(processed);
        log.debug("Сохранена запись в processed_events для eventId={}", event.getEventId());
    }

}
