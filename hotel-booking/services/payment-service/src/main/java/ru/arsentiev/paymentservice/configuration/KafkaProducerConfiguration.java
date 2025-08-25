package ru.arsentiev.paymentservice.configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;
import ru.arsentiev.dto.PaymentSucceededEventDto;

import java.util.Map;

@Configuration
public class KafkaProducerConfiguration {

    @Bean
    public ProducerFactory<Long, PaymentSucceededEventDto> producerFactory(KafkaProperties props) {
        return new DefaultKafkaProducerFactory<>(props.buildProducerProperties());
    }

    @Bean
    public KafkaTemplate<Long, PaymentSucceededEventDto> kafkaTemplate(ProducerFactory<Long, PaymentSucceededEventDto> pf) {
        return new KafkaTemplate<>(pf);
    }

    @Bean
    public NewTopic updateTopic(KafkaPropertiesConfiguration kafkaPropertiesConfiguration) {
        return TopicBuilder.name(kafkaPropertiesConfiguration.topicSucceeded())
                .partitions(kafkaPropertiesConfiguration.partitions())
                .replicas(kafkaPropertiesConfiguration.replicas())
                .configs(Map.of("cleanup.policy", "delete"))
                .build();
    }
}