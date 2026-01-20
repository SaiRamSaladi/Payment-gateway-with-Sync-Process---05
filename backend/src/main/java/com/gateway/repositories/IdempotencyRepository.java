package com.gateway.repositories;

import com.gateway.models.IdempotencyKey;
import com.gateway.models.IdempotencyKeyPK;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IdempotencyRepository
        extends JpaRepository<IdempotencyKey, IdempotencyKeyPK> {
}
