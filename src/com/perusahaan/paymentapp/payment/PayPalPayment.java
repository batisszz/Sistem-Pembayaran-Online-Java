package com.perusahaan.paymentapp.payment;

public class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal: " + amount + " for account " + email);
    }

    @Override
    public String getPaymentType() {
        return "PayPal";
    }
}