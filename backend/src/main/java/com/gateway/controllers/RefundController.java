package com.gateway.controllers;

import com.gateway.models.Refund;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments/{paymentId}/refunds")
public class RefundController {

    @PostMapping
    public Refund refund(
            @PathVariable String paymentId,
            @RequestBody Map<String, Object> body
    ) {
        Refund r = new Refund();
        return r;
    }
}
