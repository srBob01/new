package ru.arsentiev.hotelservice.repository.filter;

import ru.arsentiev.hotelservice.dto.RoomFilterWithList;

import java.util.List;

public interface RoomFilterStep {
    boolean applicable(RoomFilterWithList filter);

    List<Long> apply(RoomFilterWithList filter);
}
