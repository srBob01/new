package ru.arsentiev.hotelservice.mapper;

import org.mapstruct.*;
import ru.arsentiev.hotelservice.model.PaymentType;
import ru.arsentiev.hotelservice.dto.PaymentTypeDto;

@Mapper(componentModel = "spring")
public interface PaymentTypeMapper {
    PaymentTypeDto toDto(PaymentType entity);
}
