package com.gateway.workers;

import com.gateway.jobs.ProcessRefundJob;
import com.gateway.models.Refund;
import com.gateway.repositories.RefundRepository;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class RefundWorker {

    private final RefundRepository refundRepository;

    public RefundWorker(RefundRepository refundRepository) {
        this.refundRepository = refundRepository;
    }

    public void process(ProcessRefundJob job) throws InterruptedException {
        Refund refund = refundRepository.findById(job.getRefundId()).orElseThrow();

        Thread.sleep(3000);

        refund.setStatus("processed");
        refund.setProcessedAt(Instant.now());

        refundRepository.save(refund);
    }
}
