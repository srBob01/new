package ru.arsentiev.hotelservice.repository;

import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Pageable;
import ru.arsentiev.hotelservice.dto.HotelFilter;
import ru.arsentiev.hotelservice.model.Hotel;

public interface HotelRepositoryCustom {
    Slice<Hotel> findByFilter(HotelFilter filter, Pageable pageable);
}
