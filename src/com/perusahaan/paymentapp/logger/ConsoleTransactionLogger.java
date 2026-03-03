package com.perusahaan.paymentapp.logger;

public class ConsoleTransactionLogger implements TransactionLogger {
    @Override
    public void logTransaction(String type, double amount) {
        System.out.println("Updating log: " + type + " - " + amount);
    }
}