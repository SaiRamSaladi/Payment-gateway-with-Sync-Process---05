package com.gateway.jobs;

public class ProcessPaymentJob {
    private String paymentId;

    public ProcessPaymentJob(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getPaymentId() {
        return paymentId;
    }
}
