package ru.arsentiev.hotelservice.configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@OpenAPIDefinition(
        info = @Info(
                title = "Hotel Service API",
                version = "1.0.0",
                description = "Управление отелями, типами номеров и бронированиями"
        )
)
@Configuration
public class OpenApiConfiguration {
}

