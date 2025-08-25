package ru.arsentiev.bookingservice.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.arsentiev.bookingservice.model.ReservationStatus;
import ru.arsentiev.bookingservice.repository.ProcessedEventRepository;
import ru.arsentiev.bookingservice.repository.ReservationLockRepository;
import ru.arsentiev.bookingservice.repository.OutboxEventRepository;
import ru.arsentiev.bookingservice.repository.ReservationRepository;

import java.time.OffsetDateTime;

/**
 * Регулярные задачи очистки устаревших записей:
 * – чистка временных блокировок каждую минуту;
 * – удаление старых processed_events и outbox_events раз в день.
 */
@Component
@RequiredArgsConstructor
public class CleanupScheduler {

    private final ReservationLockRepository lockRepository;
    private final ProcessedEventRepository processedEventRepository;
    private final OutboxEventRepository outboxEventRepository;
    private final ReservationRepository reservationRepository;


    /**
     * Каждую минуту удаляет из таблицы reservation_locks
     * записи с expired_at < now().
     */
    @Scheduled(fixedRate = 60_000)
    public void purgeExpiredLocks() {
        lockRepository.deleteByExpiresAtBefore(OffsetDateTime.now());
    }

    /**
     * Каждую минуту удаляет бронирования в статусе PENDING,
     * созданные более 10 минут назад.
     */
    @Scheduled(fixedRate = 60_000)
    public void purgeStalePendingReservations() {
        OffsetDateTime threshold = OffsetDateTime.now().minusMinutes(10);
        reservationRepository
                .deleteByStatusAndCreatedAtBefore(ReservationStatus.PENDING, threshold);
    }


    /**
     * Ежедневно в полночь удаляет из processed_events
     * записи старше 3 дней.
     */
    @Scheduled(cron = "0 0 0 * * *")
    public void purgeOldProcessedEvents() {
        OffsetDateTime threshold = OffsetDateTime.now().minusDays(3);
        processedEventRepository.deleteByProcessedAtBefore(threshold);
    }

    /**
     * Ежедневно в полночь удаляет из outbox_events
     * опубликованные записи старше 3 дней.
     */
    @Scheduled(cron = "0 0 0 * * *")
    public void purgeOldOutboxEvents() {
        OffsetDateTime threshold = OffsetDateTime.now().minusDays(3);
        outboxEventRepository.deleteByCreatedAtBeforeAndPublishedTrue(threshold);
    }
}
