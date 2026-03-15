package com.billing.billing_api.controller;

import com.billing.billing_api.dto.PaymentRequest;
import com.billing.billing_api.dto.PaymentResponse;
import com.billing.billing_api.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public PaymentResponse createPayment(@RequestBody PaymentRequest request){
        return paymentService.createPayment(request);
    }
}
