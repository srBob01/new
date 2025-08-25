package ru.arsentiev.bookingservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.arsentiev.bookingservice.dto.ReservationResponseDto;
import ru.arsentiev.bookingservice.model.Reservation;

@Mapper(componentModel = "spring")
public interface ReservationResponseMapper {

    @Mapping(target = "status", expression = "java(reservation.getStatus().name())")
    ReservationResponseDto toDto(Reservation reservation);
}
