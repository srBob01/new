package ru.arsentiev.bookingservice.repository;

import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import ru.arsentiev.bookingservice.model.Reservation;
import ru.arsentiev.bookingservice.model.ReservationStatus;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReservationRepository extends CrudRepository<Reservation, Long> {
    Optional<Reservation> findReservationByIdempotencyKey(UUID idempotencyKey);

    List<Reservation> findAllByUserId(UUID userId);

    @Query("SELECT r FROM Reservation r WHERE r.startDate = :today")
    List<Reservation> findArrivals(@Param("today") LocalDate today);

    @Modifying
    @Transactional
    @Query("DELETE FROM Reservation r " +
            "WHERE r.status = :status " +
            "  AND r.createdAt < :threshold")
    void deleteByStatusAndCreatedAtBefore(
            @Param("status") ReservationStatus status,
            @Param("threshold") OffsetDateTime threshold);
}
