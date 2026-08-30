package com.ahmed.payment_platform.payment;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Transactional
    public PaymentResponseBody createPayment(PaymentRequestBody paymentRequestBody) {
        Payment payment = new Payment();
        payment.setMerchantId(paymentRequestBody.getMerchantId());
        payment.setOrderId(paymentRequestBody.getOrderId());
        payment.setAmount(paymentRequestBody.getAmount());
        payment.setCurrency(paymentRequestBody.getCurrency());
        payment.setStatus(PaymentStatus.CREATED);

        Payment savedPayment = paymentRepository.save(payment);
        return toResponse(savedPayment);
    }

    @Transactional(readOnly = true)
    public PaymentResponseBody getPaymentStatus(Long paymentId) {
        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Payment not found"));
        return toResponse(payment);
    }

    private PaymentResponseBody toResponse(Payment payment) {
        return new PaymentResponseBody(
                payment.getId(),
                payment.getMerchantId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getStatus()
        );
    }
}
