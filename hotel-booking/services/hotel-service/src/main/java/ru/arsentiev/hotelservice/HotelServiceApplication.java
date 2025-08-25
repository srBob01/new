package ru.arsentiev.hotelservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.scheduling.annotation.EnableScheduling;
import ru.arsentiev.hotelservice.configuration.KafkaPropertiesConfiguration;

@SpringBootApplication
@EnableConfigurationProperties({KafkaPropertiesConfiguration.class})
@EnableDiscoveryClient
@EnableScheduling
public class HotelServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(HotelServiceApplication.class, args);
    }

}
