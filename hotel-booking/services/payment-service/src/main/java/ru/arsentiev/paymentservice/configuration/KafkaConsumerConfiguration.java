package ru.arsentiev.paymentservice.configuration;

import org.springframework.boot.autoconfigure.kafka.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;
import ru.arsentiev.dto.PaymentRefundEventDto;
import ru.arsentiev.dto.PaymentRequestEventDto;

@Configuration
public class KafkaConsumerConfiguration {
    @Bean
    public ConsumerFactory<Long, PaymentRequestEventDto> consumerRequestFactory(KafkaProperties props) {
        return new DefaultKafkaConsumerFactory<>(props.buildConsumerProperties());
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<Long, PaymentRequestEventDto> kafkaListenerContainerRequestFactory(
            ConsumerFactory<Long, PaymentRequestEventDto> cf) {
        var factory = new ConcurrentKafkaListenerContainerFactory<Long, PaymentRequestEventDto>();
        factory.setConsumerFactory(cf);
        ContainerProperties containerProps = factory.getContainerProperties();
        containerProps.setAckMode(ContainerProperties.AckMode.MANUAL);
        containerProps.setMissingTopicsFatal(false);
        return factory;
    }

    @Bean
    public ConsumerFactory<Long, PaymentRefundEventDto> consumerRefundFactory(KafkaProperties props) {
        return new DefaultKafkaConsumerFactory<>(props.buildConsumerProperties());
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<Long, PaymentRefundEventDto> kafkaListenerContainerRefundFactory(
            ConsumerFactory<Long, PaymentRefundEventDto> cf) {
        var factory = new ConcurrentKafkaListenerContainerFactory<Long, PaymentRefundEventDto>();
        factory.setConsumerFactory(cf);
        ContainerProperties containerProps = factory.getContainerProperties();
        containerProps.setAckMode(ContainerProperties.AckMode.MANUAL);
        containerProps.setMissingTopicsFatal(false);
        return factory;
    }
}


