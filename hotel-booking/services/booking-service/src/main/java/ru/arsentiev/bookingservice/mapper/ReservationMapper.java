package ru.arsentiev.bookingservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.arsentiev.bookingservice.dto.ReservationRequestDto;
import ru.arsentiev.bookingservice.model.*;

import java.math.BigDecimal;

@Mapper(componentModel = "spring")
public interface ReservationMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Reservation toReservation(ReservationRequestDto dto,
                              BookingType bookingType,
                              PaymentType paymentType,
                              BigDecimal priceTotal,
                              ReservationStatus status);
}
