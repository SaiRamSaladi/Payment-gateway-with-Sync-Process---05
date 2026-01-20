package com.gateway.repositories;

import com.gateway.models.WebhookLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface WebhookLogRepository extends JpaRepository<WebhookLog, UUID> {
    List<WebhookLog> findByStatusAndNextRetryAtBefore(String status, Instant now);
}
