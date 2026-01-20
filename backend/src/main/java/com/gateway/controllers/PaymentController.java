package com.gateway.controllers;

import com.gateway.models.Merchant;
import com.gateway.models.Payment;
import com.gateway.repositories.MerchantRepository;
import com.gateway.repositories.PaymentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final MerchantRepository merchantRepo;
    private final PaymentRepository paymentRepo;

    public PaymentController(MerchantRepository m, PaymentRepository p) {
        this.merchantRepo = m;
        this.paymentRepo = p;
    }

    @PostMapping
    public Payment createPayment(
            @RequestHeader("X-Api-Key") String apiKey,
            @RequestHeader("X-Api-Secret") String apiSecret,
            @RequestBody Map<String, Object> body
    ) {
        Merchant merchant = merchantRepo
                .findByApiKeyAndApiSecret(apiKey, apiSecret)
                .orElseThrow();

        Payment payment = new Payment();
        payment.setStatus("pending");

        paymentRepo.save(payment);
        return payment;
    }
}
