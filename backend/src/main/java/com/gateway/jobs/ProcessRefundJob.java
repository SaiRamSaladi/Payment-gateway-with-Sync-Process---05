package com.gateway.jobs;

public class ProcessRefundJob {
    private final String refundId;

    public ProcessRefundJob(String refundId) {
        this.refundId = refundId;
    }

    public String getRefundId() {
        return refundId;
    }
}
