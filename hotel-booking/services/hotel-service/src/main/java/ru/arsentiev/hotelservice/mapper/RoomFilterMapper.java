package ru.arsentiev.hotelservice.mapper;

import org.mapstruct.Mapper;
import ru.arsentiev.hotelservice.dto.RoomFilter;
import ru.arsentiev.hotelservice.dto.RoomFilterWithList;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RoomFilterMapper {

    RoomFilterWithList toFiler(RoomFilter filter, List<Long> amenityIds, List<Long> bedTypeIds);
}
