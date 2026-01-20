package com.gateway.controllers;

import com.gateway.repositories.WebhookLogRepository;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/webhooks")
public class WebhookController {

    private final WebhookLogRepository repo;

    public WebhookController(WebhookLogRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/{id}/retry")
    public Object retry(@PathVariable UUID id) {
        var log = repo.findById(id).orElseThrow();
        log.setStatus("pending");
        log.setAttempts(0);
        repo.save(log);
        return log;
    }
}
