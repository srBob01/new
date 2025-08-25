package ru.arsentiev.bookingservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.arsentiev.bookingservice.service.RoomAllocationService;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/allocations")
@RequiredArgsConstructor
public class RoomAllocationController {
    private final RoomAllocationService allocationService;

    /**
     * Тестовый эндпоинт: запускает allocateForDate на ту дату,
     * которую передали в параметре ?date=YYYY-MM-DD
     */
    @PostMapping("/allocate")
    @ResponseStatus(HttpStatus.OK)
    public void allocateOnDate(@RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        allocationService.allocateForDate(date);
    }
}
