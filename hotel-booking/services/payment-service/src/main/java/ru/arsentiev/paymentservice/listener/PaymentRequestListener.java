package ru.arsentiev.paymentservice.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import ru.arsentiev.dto.PaymentRequestEventDto;
import ru.arsentiev.dto.PaymentSucceededEventDto;

import java.time.OffsetDateTime;

@Component
public class PaymentRequestListener {

    private static final Logger logger = LoggerFactory.getLogger(PaymentRequestListener.class);

    private final KafkaTemplate<Long, PaymentSucceededEventDto> kafkaTemplate;
    private final ru.arsentiev.paymentservice.configuration.KafkaPropertiesConfiguration kafkaProps;

    public PaymentRequestListener(
            KafkaTemplate<Long, PaymentSucceededEventDto> kafkaTemplate,
            ru.arsentiev.paymentservice.configuration.KafkaPropertiesConfiguration kafkaProps) {
        this.kafkaTemplate = kafkaTemplate;
        this.kafkaProps = kafkaProps;
    }

    @KafkaListener(
            topics = "${app.kafka.topic-request}",
            containerFactory = "kafkaListenerContainerRequestFactory")
    public void listenPaymentRequest(
            PaymentRequestEventDto requestEvent,
            Acknowledgment acknowledgment
    ) {
        try {
            // Логируем входящее событие
            logger.info("Получен запрос на оплату: eventId={}, reservationId={}, userId={}, amount={}",
                    requestEvent.getEventId(),
                    requestEvent.getReservationId(),
                    requestEvent.getUserId(),
                    requestEvent.getAmount());

            // Формируем событие об успешной оплате
            PaymentSucceededEventDto succeededEvent = new PaymentSucceededEventDto();
            succeededEvent.setEventId(requestEvent.getEventId());
            succeededEvent.setReservationId(requestEvent.getReservationId());
            succeededEvent.setUserId(requestEvent.getUserId());
            succeededEvent.setPaidAt(OffsetDateTime.now());

            // Публикуем в топик "payment-succeeded"
            kafkaTemplate.send(
                    kafkaProps.topicSucceeded(),
                    requestEvent.getReservationId(),
                    succeededEvent
            );

            // Ручное подтверждение смещения
            acknowledgment.acknowledge();

        } catch (Exception ex) {
            logger.error("Ошибка в обработчике payment-request: {}", ex.getMessage(), ex);
        }
    }
}