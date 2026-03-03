package com.perusahaan.paymentapp.payment;

public interface PaymentStrategy {
    void processPayment(double amount);
    String getPaymentType();
}