package ru.arsentiev.bookingservice.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import ru.arsentiev.bookingservice.model.OutboxEvent;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface OutboxEventRepository extends CrudRepository<OutboxEvent, UUID> {
    List<OutboxEvent> findByAggregateTypeAndPublished(String aggregateType, Boolean published);

    List<OutboxEvent> findByAggregateTypeAndEventTypeAndPublished(String aggregateType, String eventType, Boolean published);

    void deleteByCreatedAtBeforeAndPublishedTrue(OffsetDateTime time);

}
