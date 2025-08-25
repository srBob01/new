package ru.arsentiev.bookingservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ReservationRequestDto {
    private UUID userId;
    private Long roomTypeId;
    private Long bookingTypeId;
    private Long paymentTypeId;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer countRooms;
    private BigDecimal pricePerDay;
    private UUID idempotencyKey;
}

