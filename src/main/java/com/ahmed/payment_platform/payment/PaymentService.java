package com.ahmed.payment_platform.payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }
    public String createPayment(PaymentRequestBody paymentRequestBody) {
        Payment payment = new Payment();
        payment.setMerchantId(paymentRequestBody.getMerchantId());
        payment.setOrderId(paymentRequestBody.getOrderId());
        payment.setAmount(paymentRequestBody.getAmount());
        payment.setCurrency(paymentRequestBody.getCurrency());
        payment.setStatus(PaymentStatus.CREATED);
        paymentRepository.save(payment);
        return "Payment created successfully!";
    }
    public String getPaymentStatus() {
        // Logic to get payment status
        return "Payment status retrieved successfully!";
    }

}
