package com.gateway.models;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "idempotency_keys")
@IdClass(IdempotencyKeyPK.class)
public class IdempotencyKey {

    @Id
    private String key;

    @Id
    @Column(name = "merchant_id")
    private UUID merchantId;

    @Column(columnDefinition = "jsonb")
    private String response;

    private Instant expiresAt;
}
