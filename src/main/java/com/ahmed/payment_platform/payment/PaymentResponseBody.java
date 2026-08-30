package com.ahmed.payment_platform.payment;

import java.math.BigDecimal;

public class PaymentResponseBody {

    private Long paymentId;
    private Long merchantId;
    private Long orderId;
    private BigDecimal amount;
    private String currency;
    private PaymentStatus status;

    public PaymentResponseBody(
            Long paymentId,
            Long merchantId,
            Long orderId,
            BigDecimal amount,
            String currency,
            PaymentStatus status) {
        this.paymentId = paymentId;
        this.merchantId = merchantId;
        this.orderId = orderId;
        this.amount = amount;
        this.currency = currency;
        this.status = status;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public Long getMerchantId() {
        return merchantId;
    }

    public void setMerchantId(Long merchantId) {
        this.merchantId = merchantId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}
