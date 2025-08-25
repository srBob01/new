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
import ru.arsentiev.dto.PaymentRequestEventDto;

import java.util.List;
import java.util.UUID;

/**
 * Публикатор запросов на оплату в Kafka.
 * <p>
 * Периодически читает из outbox все неопубликованные
 * события ReservationPaymentRequested, отправляет их в тему
 * payment-request и помечает как опубликованные.
 * </p>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentRequestOutboxScheduler {

    private final OutboxEventRepository outboxEventRepository;
    private final KafkaTemplate<Long, PaymentRequestEventDto> kafkaTemplate;
    private final KafkaPropertiesConfiguration kafkaProps;
    private final ObjectMapper objectMapper;

    /**
     * Публикация сообщений в Kafka topic payment-request.
     * Запускается с задержкой schedulerTimeoutMs между итерациями.
     */
    @Scheduled(fixedDelayString = "${app.kafka.scheduler-timeout-ms}")
    public void publishPaymentRequests() {
        List<OutboxEvent> events = outboxEventRepository.findByAggregateTypeAndEventTypeAndPublished(
                "Reservation", "ReservationPaymentRequested", Boolean.FALSE);
        log.info("Найдено {} неопубликованных payment-request событий", events.size());

        for (OutboxEvent evt : events) {
            try {
                PaymentRequestEventDto dto = objectMapper.readValue(
                        evt.getPayload(), PaymentRequestEventDto.class);

                kafkaTemplate.send(
                        kafkaProps.topicRequest(),
                        dto.getReservationId(),
                        dto
                );

                evt.setPublished(true);
                outboxEventRepository.save(evt);
            } catch (JsonProcessingException e) {
                log.error("Ошибка десериализации payload для события {}: {}", evt.getEventId(), e.getMessage(), e);
            } catch (Exception e) {
                log.error("Не удалось отправить payment-request событие {}: {}", evt.getEventId(), e.getMessage(), e);
            }
        }
    }

}
