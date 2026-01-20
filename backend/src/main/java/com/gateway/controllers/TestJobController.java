package com.gateway.controllers;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TestJobController {

    private final RedisTemplate<String, Object> redis;

    public TestJobController(RedisTemplate<String, Object> redis) {
        this.redis = redis;
    }

    @GetMapping("/api/v1/test/jobs/status")
    public Map<String, Object> status() {
        return Map.of(
                "pending", 0,
                "processing", 0,
                "completed", 0,
                "failed", 0,
                "worker_status", "running"
        );
    }
}
