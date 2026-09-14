package com.ahmed.payment_platform.payment;

public enum PaymentStatus {
    CREATED,
    PROCESSING,
    SUCCESS,
    FAILED,
    RETRYING,
    DLQ
}
