package com.gateway.models;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    private String id;

    @Column(name = "merchant_id")
    private UUID merchantId;

    private String orderId;
    private Integer amount;
    private String currency;
    private String method;
    private String vpa;
    private String status;
    private Boolean captured = false;

    private Instant createdAt = Instant.now();

    public String getId() { return id; }
    public UUID getMerchantId() { return merchantId; }
    public Integer getAmount() { return amount; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        this.status = status;
    }
}
