package com.kafka.producer.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendBlogCreatedMessage(Object message) {
        kafkaTemplate.send("new_blog_post", message);
        System.out.println("Message sent to Kafka: " + message);
    }
}