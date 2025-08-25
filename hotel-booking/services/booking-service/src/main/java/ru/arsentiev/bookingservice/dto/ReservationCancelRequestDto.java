package ru.arsentiev.bookingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationCancelRequestDto {
    private Long reservationId;
    private UUID userId;
    private UUID idempotencyKey;
}

