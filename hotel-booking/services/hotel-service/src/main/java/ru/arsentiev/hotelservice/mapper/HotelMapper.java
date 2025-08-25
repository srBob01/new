package ru.arsentiev.hotelservice.mapper;

import org.mapstruct.*;
import ru.arsentiev.hotelservice.model.Hotel;
import ru.arsentiev.hotelservice.dto.*;

import java.util.Comparator;
import java.util.List;

@Mapper(componentModel = "spring")
public interface HotelMapper {
    @Mapping(target = "cityName", source = "entity.city.name")
    @Mapping(target = "paymentType", source = "entity.paymentType.name")
    @Mapping(target = "bookingType", source = "entity.bookingType.name")
    HotelShortDto toShortDto(Hotel entity);

    @Mapping(target = "cityName", source = "entity.city.name")
    @Mapping(target = "distanceToCenterMeters", source = "entity.distanceToCenterMeters")
    @Mapping(target = "paymentType", source = "entity.paymentType.name")
    @Mapping(target = "bookingType", source = "entity.bookingType.name")
    HotelBigDto toBigDto(Hotel entity);
}
