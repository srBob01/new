package ru.arsentiev.hotelservice.mapper;

import org.mapstruct.*;
import ru.arsentiev.hotelservice.model.BedType;
import ru.arsentiev.hotelservice.dto.BedTypeDto;

@Mapper(componentModel = "spring")
public interface BedTypeMapper {
    BedTypeDto toDto(BedType entity);
}
