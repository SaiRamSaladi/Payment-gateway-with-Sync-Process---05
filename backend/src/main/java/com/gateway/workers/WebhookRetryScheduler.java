package com.gateway.workers;

import com.gateway.models.WebhookLog;
import com.gateway.repositories.WebhookLogRepository;
import com.gateway.utils.RetryUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;

@Component
public class WebhookRetryScheduler {

    private final WebhookLogRepository repo;

    @Value("${WEBHOOK_RETRY_INTERVALS_TEST:false}")
    private boolean testMode;

    public WebhookRetryScheduler(WebhookLogRepository repo) {
        this.repo = repo;
    }

    @Scheduled(fixedDelay = 5000)
    public void retry() {
        List<WebhookLog> logs =
            repo.findByStatusAndNextRetryAtBefore("pending", Instant.now());

        for (WebhookLog log : logs) {
            int attempt = log.getAttempts() + 1;
            log.setAttempts(attempt);

            if (attempt >= 5) {
                log.setStatus("failed");
            } else {
                log.setNextRetryAt(RetryUtil.nextRetry(attempt, testMode));
            }

            log.setLastAttemptAt(Instant.now());
            repo.save(log);
        }
    }
}
