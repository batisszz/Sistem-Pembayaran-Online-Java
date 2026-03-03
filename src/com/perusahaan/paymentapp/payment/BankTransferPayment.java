package com.perusahaan.paymentapp.payment;

public class BankTransferPayment implements PaymentStrategy {
    private String accountNo;

    public BankTransferPayment(String accountNo) {
        this.accountNo = accountNo;
    }

    @Override
    public void processPayment(double amount) {
        System.out.println("Processing bank transfer: " + amount + " to account " + accountNo);
    }

    @Override
    public String getPaymentType() {
        return "Bank Transfer";
    }
}