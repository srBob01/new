package ru.arsentiev.bookingservice.listener;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import ru.arsentiev.dto.PaymentSucceededEventDto;
import ru.arsentiev.bookingservice.service.PaymentSucceededService;

/**
 * Kafka-листенер для событий об успешно проведённом платеже.
 */
@Component
@RequiredArgsConstructor
public class PaymentSucceededListener {
    private final PaymentSucceededService paymentSucceededService;

    @KafkaListener(
            topics = "${app.kafka.topic-succeeded}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onPaymentSucceeded(ConsumerRecord<Long, PaymentSucceededEventDto> record,
                                   Acknowledgment ack) {
        paymentSucceededService.confirmReservation(record.value());
        ack.acknowledge();
    }
}
