package com.kafka.producer.controller;


import com.kafka.producer.dto.BlogMessage;
import com.kafka.producer.model.Blog;
import com.kafka.producer.repository.BlogRepository;
import com.kafka.producer.kafka.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/blogs")
@RequiredArgsConstructor
public class BlogController {

    private final BlogRepository blogRepository;
    private final KafkaProducerService kafkaProducerService;

    @PostMapping("/create")
    public ResponseEntity<?> createBlog(@RequestBody Blog blog) {
        try {
            Blog savedBlog = blogRepository.save(blog);

            BlogMessage message = new BlogMessage(
                    savedBlog.getId(),
                    savedBlog.getTitle(),
                    savedBlog.getAuthor(),
                    savedBlog.getEmail()
            );

            kafkaProducerService.sendBlogCreatedMessage(message);

            return ResponseEntity.status(201).body(savedBlog);

        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error creating blog: " + e.getMessage());
        }
    }
}