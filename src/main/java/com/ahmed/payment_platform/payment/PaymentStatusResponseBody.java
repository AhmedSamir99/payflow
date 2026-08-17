package com.ahmed.payment_platform.payment;

public class PaymentStatusResponseBody {
    private Long paymentId;
    private PaymentStatus status;

    public PaymentStatusResponseBody(Long paymentId, PaymentStatus status) {
        this.paymentId = paymentId;
        this.status = status;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
