package com.billing.billing_api.controller;

import com.billing.billing_api.dto.PaymentRequest;
import com.billing.billing_api.dto.PaymentResponse;
import com.billing.billing_api.service.PaymentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Payments", description = "Payments management")
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    @Operation(summary = "Create payment", description = "Register a payment")
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    value = "{\n  \"id\": 1,\n  \"amount\": 1180,\n  \"paymentMethod\": \"VIREMENT\",\n  \"invoiceNumber\": \"INV-2026-1\"\n}"
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public PaymentResponse createPayment(@RequestBody PaymentRequest request){
        return paymentService.createPayment(request);
    }
}
