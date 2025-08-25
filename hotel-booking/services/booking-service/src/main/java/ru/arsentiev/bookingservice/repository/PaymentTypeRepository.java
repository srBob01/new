package ru.arsentiev.bookingservice.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.arsentiev.bookingservice.model.PaymentType;

@Repository
public interface PaymentTypeRepository extends CrudRepository<PaymentType, Long> {
}
