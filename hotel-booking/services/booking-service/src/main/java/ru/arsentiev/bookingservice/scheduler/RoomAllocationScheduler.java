package ru.arsentiev.bookingservice.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.arsentiev.bookingservice.service.RoomAllocationService;

@Component
@RequiredArgsConstructor
public class RoomAllocationScheduler {
    private final RoomAllocationService allocationService;

    /**
     * Каждый день в 12:01 запускаем распределение номеров
     */
    @Scheduled(cron = "0 1 12 * * *")
    public void daily() {
        allocationService.allocateForToday();
    }
}

