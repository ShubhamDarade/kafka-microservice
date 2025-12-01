package com.kafka.consumer.consumer;

import com.kafka.consumer.dto.BlogMessage;
import com.kafka.consumer.service.EmailService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BlogConsumer {

    private final EmailService emailService;

    @KafkaListener(topics = "new_blog_post", groupId = "notification-group")
    public void consume(BlogMessage message) {
        System.out.println("Received message from Kafka: " + message);

        emailService.sendBlogNotification(message);
    }
}