package ru.arsentiev.bookingservice.model;

public enum PaymentTiming {
    IMMEDIATE,  // онлайн-оплата (QR, карта, перевод)
    ON_ARRIVAL  // оплата при заезде (наличные/карта на месте)
}
