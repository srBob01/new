package ru.arsentiev.bookingservice.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.arsentiev.bookingservice.model.RoomAssignment;

import java.time.LocalDate;
import java.util.List;

public interface RoomAssignmentRepository extends JpaRepository<RoomAssignment, Long> {
    @Modifying
    @Transactional
    @Query("DELETE FROM RoomAssignment ra WHERE ra.reservationId IN " +
            "(SELECT r.id FROM Reservation r WHERE r.endDate = :today)")
    void deleteByExpiredReservations(@Param("today") LocalDate today);

    List<RoomAssignment> findRoomAssignmentByReservationIdOrderByIndexInReservation(Long reservationId);
}
