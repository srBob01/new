package ru.arsentiev.bookingservice.repository.dto;

import java.time.LocalDate;

public interface AvailabilityInfo {
    LocalDate getDate();

    Integer getAvailableRooms();
}