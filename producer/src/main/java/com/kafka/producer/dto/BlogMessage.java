package com.kafka.producer.dto;

public record BlogMessage(
        String blogId,
        String title,
        String author,
        String email
) {}