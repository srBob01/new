package ru.arsentiev.hotelservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ru.arsentiev.hotelservice.model.RoomTypeAvailability;

import java.time.LocalDate;

@Repository
public interface RoomTypeAvailabilityRepository extends JpaRepository<RoomTypeAvailability, Long> {

    @Modifying
    @Query("""
              UPDATE RoomTypeAvailability r
              SET r.availableRooms = :available
              WHERE r.roomType.id = :roomTypeId
                AND r.date = :date
            """)
    int updateAvailable(Long roomTypeId, LocalDate date, int available);

}
