package com.ahmed.payment_platform.payment;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
    @PostMapping
    public PaymentResponseBody createPayment(@Valid @RequestBody PaymentRequestBody paymentRequestBody) {
        return paymentService.createPayment(paymentRequestBody);
    }

    @GetMapping("/{paymentId}")
    public PaymentStatusResponseBody getPaymentStatus(@PathVariable Long paymentId) {
        return paymentService.getPaymentStatus(paymentId);
    }

}
