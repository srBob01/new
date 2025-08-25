package ru.arsentiev.bookingservice.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.arsentiev.bookingservice.model.ReservationLock;

import java.time.OffsetDateTime;

@Repository
public interface ReservationLockRepository extends CrudRepository<ReservationLock, Long> {
    void deleteByExpiresAtBefore(OffsetDateTime expiresAtBefore);
}