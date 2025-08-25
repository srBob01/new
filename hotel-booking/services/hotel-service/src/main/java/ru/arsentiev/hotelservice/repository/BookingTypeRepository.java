package ru.arsentiev.hotelservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.arsentiev.hotelservice.model.BookingType;

@Repository
public interface BookingTypeRepository extends JpaRepository<BookingType, Long> {
}

