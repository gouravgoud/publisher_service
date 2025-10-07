package com.example.publisher.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class PublisherController {

    @Autowired
    private StringRedisTemplate redisTemplate;

    private static final String TOPIC = "my-channel";

    // GET endpoint (http://localhost:8081/publish?message=HelloFromGET)
    @GetMapping("/publish")
    public String publishGet(@RequestParam String message) {
        redisTemplate.convertAndSend(TOPIC, message);
        return "Message published (GET): " + message;
    }

    // POST endpoint
    @PostMapping("/publish")
    public String publishPost(@RequestParam String message) {
        redisTemplate.convertAndSend(TOPIC, message);
        return "Message published (POST): " + message;
    }
}
