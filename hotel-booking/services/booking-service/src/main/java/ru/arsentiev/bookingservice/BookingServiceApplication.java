package ru.arsentiev.bookingservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.scheduling.annotation.EnableScheduling;
import ru.arsentiev.bookingservice.configuration.KafkaPropertiesConfiguration;

@EnableConfigurationProperties({KafkaPropertiesConfiguration.class})
@EnableScheduling
@EnableDiscoveryClient
@SpringBootApplication
public class BookingServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookingServiceApplication.class, args);
    }

}
