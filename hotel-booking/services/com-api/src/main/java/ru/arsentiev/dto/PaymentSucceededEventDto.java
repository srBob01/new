package ru.arsentiev.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public class PaymentSucceededEventDto {
    private UUID eventId;
    private Long reservationId;
    private UUID userId;
    private OffsetDateTime paidAt;

    public PaymentSucceededEventDto(UUID eventId, Long reservationId, UUID userId, OffsetDateTime paidAt) {
        this.eventId = eventId;
        this.userId = userId;
        this.reservationId = reservationId;
        this.paidAt = paidAt;
    }

    public PaymentSucceededEventDto() {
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

    public OffsetDateTime getPaidAt() {
        return paidAt;
    }

    public void setPaidAt(OffsetDateTime paidAt) {
        this.paidAt = paidAt;
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        this.userId = userId;
    }
}
