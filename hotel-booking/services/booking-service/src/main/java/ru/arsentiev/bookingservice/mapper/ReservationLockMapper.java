package ru.arsentiev.bookingservice.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.arsentiev.bookingservice.dto.ReservationRequestDto;
import ru.arsentiev.bookingservice.model.ReservationLock;

import java.time.OffsetDateTime;

@Mapper(componentModel = "spring")
public interface ReservationLockMapper {
    @Mapping(target = "id", ignore = true)
    ReservationLock toReservationLock(ReservationRequestDto dto, OffsetDateTime expiresAt);
}
