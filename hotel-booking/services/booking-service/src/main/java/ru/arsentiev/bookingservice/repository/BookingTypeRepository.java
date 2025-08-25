package ru.arsentiev.bookingservice.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.arsentiev.bookingservice.model.BookingType;

@Repository
public interface BookingTypeRepository extends CrudRepository<BookingType, Long> {
}
