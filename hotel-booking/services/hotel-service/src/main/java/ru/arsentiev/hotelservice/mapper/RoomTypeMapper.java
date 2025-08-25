package ru.arsentiev.hotelservice.mapper;

import org.mapstruct.*;
import ru.arsentiev.hotelservice.model.*;
import ru.arsentiev.hotelservice.dto.*;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

@Mapper(componentModel = "spring")
public interface RoomTypeMapper {

    @Mapping(target = "hotelName", source = "entity.hotel.name")
    @Mapping(target = "stars", source = "entity.hotel.stars")
    @Mapping(target = "pricePerDay", source = "entity.price")
    @Mapping(target = "pricePerPeriod", expression = "java(calculatePeriod(entity.getPrice(), days, countRooms))")
    @Mapping(target = "photoUrls", expression = "java(mapPhotos(entity.getPhotos()))")
    RoomTypeShortDto toShortDto(RoomType entity, long days, long countRooms);

    @Mapping(target = "hotelName", source = "entity.hotel.name")
    @Mapping(target = "cityName", source = "entity.hotel.city.name")
    @Mapping(target = "stars", source = "entity.hotel.stars")
    @Mapping(target = "bookingType", source = "entity.hotel.bookingType.name")
    @Mapping(target = "paymentType", source = "entity.hotel.paymentType.name")
    @Mapping(target = "pricePerDay", source = "entity.price")
    @Mapping(target = "pricePerPeriod", expression = "java(calculatePeriod(entity.getPrice(), days, countRooms))")
    @Mapping(target = "amenities", expression = "java(mapAmenities(entity.getAmenities()))")
    @Mapping(target = "bedTypes", expression = "java(mapBedTypes(entity.getBeds()))")
    @Mapping(target = "photoUrls", expression = "java(mapPhotos(entity.getPhotos()))")
    RoomTypeBigDto toBigDto(RoomType entity, long days, long countRooms);

    default List<String> mapPhotos(Set<RoomTypePhoto> photos) {
        return photos.stream()
                .sorted(Comparator.comparingInt(RoomTypePhoto::getDisplayOrder))
                .map(RoomTypePhoto::getUrl)
                .toList();
    }

    default List<String> mapAmenities(Set<RoomTypeAmenity> list) {
        return list.stream()
                .map(rt -> rt.getAmenity().getName())
                .toList();
    }

    default List<String> mapBedTypes(Set<RoomTypeBed> list) {
        return list.stream()
                .map(rt -> rt.getBedType().getName())
                .toList();
    }

    default BigDecimal calculatePeriod(BigDecimal price, long days, long countRooms) {
        return price
                .multiply(BigDecimal.valueOf(days))
                .multiply(BigDecimal.valueOf(countRooms));
    }
}