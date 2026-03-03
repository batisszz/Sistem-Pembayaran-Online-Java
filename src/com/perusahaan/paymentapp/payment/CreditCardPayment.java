package com.perusahaan.paymentapp.payment;

public class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;

    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card: " + amount + " for card " + cardNumber);
    }

    @Override
    public String getPaymentType() {
        return "Credit Card";
    }
}