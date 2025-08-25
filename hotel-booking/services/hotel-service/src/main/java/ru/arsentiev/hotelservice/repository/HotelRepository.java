package ru.arsentiev.hotelservice.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import ru.arsentiev.hotelservice.model.Hotel;

import java.util.Optional;

public interface HotelRepository extends
        JpaRepository<Hotel, Long>,
        HotelRepositoryCustom {

    /**
     * Подгружаем city, paymentType, bookingType и фото одной командой.
     */
    @EntityGraph(attributePaths = {
            "city",
            "paymentType",
            "bookingType"
    })
    Optional<Hotel> findWithDetailsById(Long id);
}
