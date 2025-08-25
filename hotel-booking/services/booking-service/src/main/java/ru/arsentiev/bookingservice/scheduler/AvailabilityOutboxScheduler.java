package ru.arsentiev.bookingservice.scheduler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.arsentiev.bookingservice.configuration.KafkaPropertiesConfiguration;
import ru.arsentiev.bookingservice.model.OutboxEvent;
import ru.arsentiev.bookingservice.repository.OutboxEventRepository;
import ru.arsentiev.dto.RoomTypeAvailabilityEvent;

import java.util.List;

/**
 * Публикатор событий изменения доступности в Kafka.
 * Считает из outbox все неопубликованные RoomTypeAvailability* события,
 * отправляет их в тему и помечает как опубликованные.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class AvailabilityOutboxScheduler {

    private final OutboxEventRepository outboxEventRepository;
    private final KafkaTemplate<Long, RoomTypeAvailabilityEvent> kafkaTemplate;
    private final KafkaPropertiesConfiguration kafkaProps;
    private final ObjectMapper objectMapper;

    /**
     * Каждые 5 секунд:
     * 1) Берёт все неопубликованные события типа RoomTypeAvailability
     * 2) Десериализует payload в DTO
     * 3) Отправляет в Kafka topic room-type-availability
     * 4) Помечает outboxEvent.published = true
     */
    @Scheduled(fixedDelayString = "${app.kafka.scheduler-timeout-ms}")
    public void publishAvailabilityEvents() {
        List<OutboxEvent> events = outboxEventRepository
                .findByAggregateTypeAndPublished("RoomTypeAvailability", Boolean.FALSE);
        log.info("Найдено {} outbox неопубликованных событий", events.size());

        for (OutboxEvent evt : events) {
            try {
                // Десериализация из JSON в DTO
                RoomTypeAvailabilityEvent dto = objectMapper.readValue(
                        evt.getPayload(), RoomTypeAvailabilityEvent.class);

                // Отправка в Kafka
                kafkaTemplate.send(
                        kafkaProps.topicAvailability(),
                        dto.getRoomTypeId(),
                        dto
                );
                log.debug("Отправлено событие availability: roomTypeId={}, date={}, available={}",
                        dto.getRoomTypeId(), dto.getDate(), dto.getAvailableRooms());

                // Пометка опубликованного
                evt.setPublished(true);
                outboxEventRepository.save(evt);
            } catch (JsonProcessingException e) {
                log.error("Ошибка десериализации payload для события {}: {}", evt.getEventId(), e.getMessage(), e);
            } catch (Exception e) {
                log.error("Не удалось отправить событие {}: {}", evt.getEventId(), e.getMessage(), e);
            }
        }
    }

}
