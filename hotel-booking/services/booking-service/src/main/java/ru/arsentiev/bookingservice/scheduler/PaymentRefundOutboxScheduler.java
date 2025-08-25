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
import ru.arsentiev.dto.PaymentRefundEventDto;

import java.util.List;

/**
 * Публикатор событий возврата платежей в Kafka.
 * <p>
 * Регулярно читает из outbox неопубликованные события
 * ReservationRefundRequested, отправляет их в тему payment-refund
 * и помечает как опубликованные.
 * </p>
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class PaymentRefundOutboxScheduler {

    private final OutboxEventRepository outboxEventRepository;
    private final KafkaTemplate<Long, PaymentRefundEventDto> kafkaTemplate;
    private final KafkaPropertiesConfiguration kafkaProps;
    private final ObjectMapper objectMapper;

    /**
     * Отправка сообщений в Kafka topic payment-refund.
     * Запускается с задержкой, указанной в app.kafka.scheduler-timeout-ms.
     */
    @Scheduled(fixedDelayString = "${app.kafka.scheduler-timeout-ms}")
    public void publishRefunds() {
        List<OutboxEvent> events = outboxEventRepository.findByAggregateTypeAndEventTypeAndPublished(
                "Reservation", "ReservationRefundRequested", Boolean.FALSE);
        log.info("Найдено {} неопубликованных refund-событий", events.size());

        for (OutboxEvent evt : events) {
            try {
                // Преобразуем JSON-пейлоуд в DTO
                PaymentRefundEventDto dto = objectMapper.readValue(
                        evt.getPayload(),
                        PaymentRefundEventDto.class
                );

                // Отправляем в Kafka
                kafkaTemplate.send(
                        kafkaProps.topicRefund(),
                        dto.getReservationId(),
                        dto
                );
                // Помечаем как опубликованное
                evt.setPublished(true);
                outboxEventRepository.save(evt);
            } catch (JsonProcessingException e) {
                log.error("Ошибка десериализации payload для события {}: {}", evt.getEventId(), e.getMessage(), e);
            } catch (Exception e) {
                log.error("Не удалось отправить refund-событие {}: {}", evt.getEventId(), e.getMessage(), e);
            }
        }
    }

}
