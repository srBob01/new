package ru.arsentiev.bookingservice.exception;

public class ReservationLockConflictException extends RuntimeException {
    public ReservationLockConflictException(String message) {
        super(message);
    }
}
