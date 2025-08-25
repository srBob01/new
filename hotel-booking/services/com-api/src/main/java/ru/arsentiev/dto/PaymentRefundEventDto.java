package ru.arsentiev.dto;

import java.math.BigDecimal;
import java.util.UUID;

public class PaymentRefundEventDto {
    private UUID eventId;
    private Long reservationId;
    private UUID userId;
    private BigDecimal amount;

    public PaymentRefundEventDto(UUID eventId, Long reservationId, UUID userId, BigDecimal amount) {
        this.eventId = eventId;
        this.reservationId = reservationId;
        this.userId = userId;
        this.amount = amount;
    }

    public PaymentRefundEventDto() {
    }

    public UUID getEventId() {
        return eventId;
    }

    public void setEventId(UUID eventId) {
        this.eventId = eventId;
    }

    public Long getReservationId() {
        return reservationId;
    }

    public void setReservationId(Long reservationId) {
        this.reservationId = reservationId;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
