package ru.arsentiev.hotelservice.mapper;

import org.mapstruct.*;
import ru.arsentiev.hotelservice.model.BookingType;
import ru.arsentiev.hotelservice.dto.BookingTypeDto;

@Mapper(componentModel = "spring")
public interface BookingTypeMapper {
    BookingTypeDto toDto(BookingType entity);
}
