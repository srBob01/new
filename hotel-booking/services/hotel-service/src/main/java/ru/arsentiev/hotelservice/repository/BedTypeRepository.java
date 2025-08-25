package ru.arsentiev.hotelservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.arsentiev.hotelservice.model.BedType;

@Repository
public interface BedTypeRepository extends JpaRepository<BedType, Long> {
}
