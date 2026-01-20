package com.gateway.models;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "merchants")
public class Merchant {

    @Id
    @GeneratedValue
    private UUID id;

    private String name;
    private String email;
    private String apiKey;
    private String apiSecret;
    private String webhookUrl;
    private String webhookSecret;

    public UUID getId() { return id; }
    public String getApiKey() { return apiKey; }
    public String getApiSecret() { return apiSecret; }
}
