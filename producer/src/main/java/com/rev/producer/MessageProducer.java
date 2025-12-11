package com.rev.producer;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {

    @Value("${spring.kafka.topic.demo-topic}")
    private String topic;

    private final KafkaTemplate<String, String> kafkaTemplate;

    public MessageProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

//    @Scheduled(fixedRate = 5000)
//
//    public void sendMessage() {
//        String message = "Hello from Producer at " + System.currentTimeMillis();
//        kafkaTemplate.send(topic, message);
//        System.out.println("Sent message: " + message);
//    }

    public void sendMessage(String message) {
        kafkaTemplate.send(topic, message);
        System.out.println("Sent message via API: " + message);
    }
}