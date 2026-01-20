package com.gateway.models;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "webhook_logs")
public class WebhookLog {

    @Id
    @GeneratedValue
    private UUID id;

    private String event;
    private String status = "pending";
    private int attempts = 0;

    private Instant nextRetryAt;
    private Instant lastAttemptAt;

    @Column(columnDefinition = "jsonb")
    private String payload;

    private Integer responseCode;
}
