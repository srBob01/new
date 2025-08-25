package ru.arsentiev.paymentservice.configuration;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "app.kafka", ignoreUnknownFields = false)
public record KafkaPropertiesConfiguration(
        @Min(1) int partitions,
        @Min(1) int replicas,
        @Min(1) int schedulerTimeoutMs,
        @NotEmpty String topicRequest,
        @NotEmpty String topicRefund,
        @NotEmpty String topicSucceeded
) {
}

