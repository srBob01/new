package ru.arsentiev.hotelservice.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import ru.arsentiev.hotelservice.dto.RoomFilterWithList;
import ru.arsentiev.hotelservice.model.RoomType;

public interface RoomTypeRepositoryCustom {
    Slice<RoomType> findByFilter(RoomFilterWithList rf, Pageable pageable);
}

