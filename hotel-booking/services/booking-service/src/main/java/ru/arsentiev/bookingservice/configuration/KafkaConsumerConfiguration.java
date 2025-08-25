package ru.arsentiev.bookingservice.configuration;

import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import ru.arsentiev.dto.RoomTypeAvailabilityEvent;

@Configuration
public class KafkaConsumerConfiguration {
    @Bean
    public ConsumerFactory<Long, RoomTypeAvailabilityEvent> consumerFactory(KafkaProperties props) {
        return new DefaultKafkaConsumerFactory<>(props.buildConsumerProperties());
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<Long, RoomTypeAvailabilityEvent> kafkaListenerContainerFactory(
            ConsumerFactory<Long, RoomTypeAvailabilityEvent> cf, KafkaPropertiesConfiguration appKafka) {
        var factory = new ConcurrentKafkaListenerContainerFactory<Long, RoomTypeAvailabilityEvent>();
        factory.setConsumerFactory(cf);
        factory.setConcurrency(appKafka.concurrency());
        ContainerProperties containerProps = factory.getContainerProperties();
        containerProps.setAckMode(ContainerProperties.AckMode.MANUAL);
        containerProps.setMissingTopicsFatal(false);
        return factory;
    }
}

