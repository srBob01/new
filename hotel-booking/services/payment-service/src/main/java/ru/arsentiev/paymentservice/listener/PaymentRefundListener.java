package ru.arsentiev.paymentservice.listener;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import ru.arsentiev.dto.PaymentRefundEventDto;

/**
 * Слушатель, который подписывается на топик "payment-refund".
 * Просто логируем информацию о возврате.
 */
@Component
public class PaymentRefundListener {

    private static final Logger logger = LoggerFactory.getLogger(PaymentRefundListener.class);

    @KafkaListener(
            topics = "${app.kafka.topic-refund}",
            containerFactory = "kafkaListenerContainerRefundFactory")
    public void listenPaymentRefund(
            PaymentRefundEventDto refundEvent,
            Acknowledgment acknowledgment
    ) {
        try {
            logger.info("Получено событие возврата платежа: eventId={}, reservationId={}, userId={}, amount={}",
                    refundEvent.getEventId(),
                    refundEvent.getReservationId(),
                    refundEvent.getUserId(),
                    refundEvent.getAmount()
            );

            acknowledgment.acknowledge();

        } catch (Exception ex) {
            logger.error("Ошибка в обработчике payment-refund: {}", ex.getMessage(), ex);
        }
    }
}
