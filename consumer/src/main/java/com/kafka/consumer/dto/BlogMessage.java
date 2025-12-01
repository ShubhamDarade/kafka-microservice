package com.kafka.consumer.dto;

public record BlogMessage(
        String blogId,
        String title,
        String author,
        String email
) {}