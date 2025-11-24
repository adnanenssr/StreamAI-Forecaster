package com.streaming.kafka.streaming;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@EnableFeignClients
@SpringBootApplication
public class KafkaStreamingApplication {

	public static void main(String[] args) {
		SpringApplication.run(KafkaStreamingApplication.class, args);
	}

}
