package ru.arsentiev.hotelservice.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.arsentiev.hotelservice.repository.ProcessedEventRepository;


import java.time.OffsetDateTime;

@Component
@RequiredArgsConstructor
public class CleanupScheduler {
    private final ProcessedEventRepository processedEventRepository;

    /**
     * Ежедневно в полночь удаляет из processed_events
     * записи старше 3 дней.
     */
    @Scheduled(cron = "0 0 0 * * *")
    public void purgeOldProcessedEvents() {
        OffsetDateTime threshold = OffsetDateTime.now().minusDays(3);
        processedEventRepository.deleteByProcessedAtBefore(threshold);
    }
}
