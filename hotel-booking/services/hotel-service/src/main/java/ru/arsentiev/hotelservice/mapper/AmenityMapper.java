package ru.arsentiev.hotelservice.mapper;

import org.mapstruct.*;
import ru.arsentiev.hotelservice.model.Amenity;
import ru.arsentiev.hotelservice.dto.AmenityDto;

@Mapper(componentModel = "spring")
public interface AmenityMapper {
    AmenityDto toDto(Amenity entity);
}
