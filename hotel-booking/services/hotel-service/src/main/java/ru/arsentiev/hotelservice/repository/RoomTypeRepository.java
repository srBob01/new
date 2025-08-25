package ru.arsentiev.hotelservice.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.arsentiev.hotelservice.model.RoomType;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RoomTypeRepository extends
        JpaRepository<RoomType, Long>,
        RoomTypeRepositoryCustom {

    @EntityGraph(attributePaths = {
            "hotel",
            "hotel.city",
            "hotel.paymentType",
            "hotel.bookingType",
            "photos",
            "amenities.amenity",
            "beds.bedType"
    })
    Optional<RoomType> findWithDetailsById(Long id);

    @Query("""
              SELECT DISTINCT rt
              FROM RoomType rt
              JOIN FETCH rt.hotel h
              JOIN FETCH h.city
              JOIN FETCH h.bookingType
              JOIN FETCH h.paymentType
              LEFT JOIN FETCH rt.photos p
              WHERE h.id = :hotelId
            """)
    List<RoomType> findAllByHotelIdWithDetails(@Param("hotelId") Long hotelId);

    @Query("""
              SELECT COUNT(av)
              FROM RoomTypeAvailability av
              WHERE av.roomType.id = :roomTypeId
                AND av.date BETWEEN :checkIn AND :checkOutMinusOne
                AND av.availableRooms >= :countRooms
            """)
    long countAvailableDays(
            @Param("roomTypeId") Long roomTypeId,
            @Param("checkIn") LocalDate checkIn,
            @Param("checkOutMinusOne") LocalDate checkOutMinusOne,
            @Param("countRooms") Integer countRooms);

}
