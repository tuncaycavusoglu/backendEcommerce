package com.shoevault.ecommerce.controller;

import com.shoevault.ecommerce.dto.*;
import com.shoevault.ecommerce.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create-intent")
    public ResponseEntity<PaymentIntentDTO> createPaymentIntent(
            @Valid @RequestBody PaymentCreateDTO dto) {
        return ResponseEntity.ok(paymentService.createPaymentIntent(dto));
    }
}
