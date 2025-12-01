package com.kafka.consumer.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import com.kafka.consumer.dto.BlogMessage;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    @Value("${smtp.from}")
    private String fromEmail;

    @Value("${smtp.to}")
    private String toEmail;

    public void sendBlogNotification(BlogMessage blog) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(toEmail);
        message.setSubject("New Blog Post: " + blog.title());
        message.setText(
                "A new blog post titled \"" + blog.title() + "\" has been published by "
                        + blog.author() + ".\n\nCheck it out!"
        );

        mailSender.send(message);
        System.out.println("Notification email sent!");
    }
}