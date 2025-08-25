package ru.arsentiev.hotelservice.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.arsentiev.hotelservice.model.ProcessedEvent;

import java.time.OffsetDateTime;
import java.util.UUID;

@Repository
public interface ProcessedEventRepository extends CrudRepository<ProcessedEvent, UUID> {
    void deleteByProcessedAtBefore(OffsetDateTime time);
}