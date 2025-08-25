package ru.arsentiev.bookingservice.repository;


import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.arsentiev.bookingservice.model.RoomTypeAvailability;
import ru.arsentiev.bookingservice.repository.dto.AvailabilityInfo;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface RoomTypeAvailabilityRepository extends CrudRepository<RoomTypeAvailability, Long> {
    @Modifying
    @Transactional
    @Query(value = """
            UPDATE room_type_availability
               SET available_rooms = available_rooms - :countRooms
             WHERE room_type_id = :roomTypeId
               AND date >= :startDate
               AND date < :endDate
               AND available_rooms >= :countRooms
             RETURNING date, available_rooms
            """, nativeQuery = true)
    List<AvailabilityInfo> decrementAvailabilityReturning(
            @Param("roomTypeId") Long roomTypeId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("countRooms") Integer countRooms);

    @Modifying
    @Transactional
    @Query(value = """
            UPDATE room_type_availability
               SET available_rooms = available_rooms + :countRooms
             WHERE room_type_id = :roomTypeId
               AND date >= :startDate
               AND date < :endDate
             RETURNING date, available_rooms
            """, nativeQuery = true)
    List<AvailabilityInfo> incrementAvailabilityReturning(
            @Param("roomTypeId") Long roomTypeId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("countRooms") Integer countRooms);
}