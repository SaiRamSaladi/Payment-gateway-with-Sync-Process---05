package com.gateway.models;

import java.io.Serializable;
import java.util.UUID;

public class IdempotencyKeyPK implements Serializable {
    private String key;
    private UUID merchantId;
}
