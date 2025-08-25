package ru.arsentiev.hotelservice.listener;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;
import ru.arsentiev.dto.RoomTypeAvailabilityEvent;
import ru.arsentiev.hotelservice.service.RoomTypeAvailabilityService;

@Component
@RequiredArgsConstructor
public class RoomTypeAvailabilityListener {

    private final RoomTypeAvailabilityService availabilityService;

    @KafkaListener(
            topics = "${app.kafka.topic}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void listen(ConsumerRecord<Long, RoomTypeAvailabilityEvent> record,
                       Acknowledgment ack) {
        availabilityService.updateAvailability(record.value());
        ack.acknowledge();
    }
}

