package ru.arsentiev.bookingservice.model;

public enum ReservationStatus {
    PENDING,    // ожидает оплаты/подтверждения
    CONFIRMED,  // оплачено или оплата при заезде
    CANCELLED,  // отменено пользователем
    EXPIRED     // автоматически отменено по таймауту
}
