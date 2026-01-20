package com.gateway.workers;

import com.gateway.jobs.ProcessPaymentJob;
import com.gateway.models.Payment;
import com.gateway.repositories.PaymentRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class PaymentWorker {

    private final PaymentRepository paymentRepository;
    private final RedisTemplate<String, Object> redis;

    public PaymentWorker(PaymentRepository repo, RedisTemplate<String, Object> redis) {
        this.paymentRepository = repo;
        this.redis = redis;
    }

    public void process(ProcessPaymentJob job) throws InterruptedException {
        Payment payment = paymentRepository.findById(job.getPaymentId()).orElseThrow();

        Thread.sleep(1000);

        boolean success = new Random().nextBoolean();
        payment.setStatus(success ? "success" : "failed");

        paymentRepository.save(payment);
    }
}
