package ru.arsentiev.bookingservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.arsentiev.bookingservice.model.Room;

import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {
    @Query(value = """
               SELECT r.room_number
                 FROM rooms r
            LEFT JOIN room_assignments ra
                   ON ra.room_type_id = r.room_type_id
                  AND ra.room_number  = r.room_number
                WHERE ra.room_number IS NULL
                  AND r.room_type_id = :typeId
                LIMIT :count
            """, nativeQuery = true)
    List<String> findFreeRoomNumbers(@Param("typeId") Long typeId,
                                     @Param("count") int count);
}
