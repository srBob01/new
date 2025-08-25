package ru.arsentiev.paymentservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.kafka.annotation.EnableKafka;
import ru.arsentiev.paymentservice.configuration.KafkaPropertiesConfiguration;

@EnableKafka
@EnableDiscoveryClient
@EnableConfigurationProperties({KafkaPropertiesConfiguration.class})
@SpringBootApplication
public class PaymentServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentServiceApplication.class, args);
    }

}
