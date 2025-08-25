package ru.arsentiev.bookingservice.configuration;

import java.util.Map;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import ru.arsentiev.dto.PaymentRefundEventDto;
import ru.arsentiev.dto.PaymentRequestEventDto;
import ru.arsentiev.dto.RoomTypeAvailabilityEvent;

@Configuration
public class KafkaProducerConfiguration {

    @Bean
    public ProducerFactory<Long, PaymentRequestEventDto> producerRequestFactory(KafkaProperties props) {
        return new DefaultKafkaProducerFactory<>(props.buildProducerProperties());
    }

    @Bean
    public KafkaTemplate<Long, PaymentRequestEventDto> kafkaRequestTemplate(ProducerFactory<Long, PaymentRequestEventDto> pf) {
        return new KafkaTemplate<>(pf);
    }

    @Bean
    public ProducerFactory<Long, PaymentRefundEventDto> producerRefundFactory(KafkaProperties props) {
        return new DefaultKafkaProducerFactory<>(props.buildProducerProperties());
    }

    @Bean
    public KafkaTemplate<Long, PaymentRefundEventDto> kafkaRefundTemplate(ProducerFactory<Long, PaymentRefundEventDto> pf) {
        return new KafkaTemplate<>(pf);
    }

    @Bean
    public ProducerFactory<Long, RoomTypeAvailabilityEvent> producerAvailabilityFactory(KafkaProperties props) {
        return new DefaultKafkaProducerFactory<>(props.buildProducerProperties());
    }

    @Bean
    public KafkaTemplate<Long, RoomTypeAvailabilityEvent> kafkaAvailabilityTemplate(ProducerFactory<Long, RoomTypeAvailabilityEvent> pf) {
        return new KafkaTemplate<>(pf);
    }

    @Bean
    public NewTopic updateTopicRequest(KafkaPropertiesConfiguration kafkaPropertiesConfiguration) {
        return TopicBuilder.name(kafkaPropertiesConfiguration.topicRequest())
                .partitions(kafkaPropertiesConfiguration.partitions())
                .replicas(kafkaPropertiesConfiguration.replicas())
                .configs(Map.of("cleanup.policy", "delete"))
                .build();
    }

    @Bean
    public NewTopic updateTopicRefund(KafkaPropertiesConfiguration kafkaPropertiesConfiguration) {
        return TopicBuilder.name(kafkaPropertiesConfiguration.topicRefund())
                .partitions(kafkaPropertiesConfiguration.partitions())
                .replicas(kafkaPropertiesConfiguration.replicas())
                .configs(Map.of("cleanup.policy", "delete"))
                .build();
    }

    @Bean
    public NewTopic updateTopicAvailability(KafkaPropertiesConfiguration kafkaPropertiesConfiguration) {
        return TopicBuilder.name(kafkaPropertiesConfiguration.topicAvailability())
                .partitions(kafkaPropertiesConfiguration.partitions())
                .replicas(kafkaPropertiesConfiguration.replicas())
                .configs(Map.of("cleanup.policy", "delete"))
                .build();
    }
}