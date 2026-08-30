package com.ahmed.payment_platform.payment;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentResponseBody> createPayment(
            @Valid @RequestBody PaymentRequestBody paymentRequestBody) {
        PaymentResponseBody body = paymentService.createPayment(paymentRequestBody);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping("/{paymentId}")
    public PaymentResponseBody getPaymentStatus(@PathVariable Long paymentId) {
        return paymentService.getPaymentStatus(paymentId);
    }
}
