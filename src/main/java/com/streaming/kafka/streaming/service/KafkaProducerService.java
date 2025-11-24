package com.streaming.kafka.streaming.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
@Service
public class KafkaProducerService {

    private final KafkaTemplate<String , String> kafkaTemplate ;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String message) {
        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send("coingeck_data",  message );
        System.out.println("Sent: " + message);
        future.whenComplete((result, ex) -> {
            if (ex == null) {
                System.out.println(result);
            }
            else {
                try {
                    throw ex ;
                } catch (Throwable e) {
                    throw new RuntimeException(e);
                }
            }
        });
    }
}
