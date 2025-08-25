package ru.arsentiev.hotelservice.configuration;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "app.kafka", ignoreUnknownFields = false)
public record KafkaPropertiesConfiguration(
        @NotEmpty String topic,
        @Min(1) int concurrency,
        @Min(1) int retryMaxAttempts,
        @Min(0) long retryBackoffMs
) {
}
