package com.gateway.models;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "refunds")
public class Refund {

    @Id
    private String id;

    @Column(name = "payment_id")
    private String paymentId;

    @Column(name = "merchant_id")
    private UUID merchantId;

    private Integer amount;
    private String reason;
    private String status = "pending";

    private Instant createdAt = Instant.now();
}
public void setStatus(String status) {
    this.status = status;
}

public void setProcessedAt(Instant time) {
    this.processedAt = time;
}

