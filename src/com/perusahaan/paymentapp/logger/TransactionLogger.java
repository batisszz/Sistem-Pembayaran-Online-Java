package com.perusahaan.paymentapp.logger;

public interface TransactionLogger {
    void logTransaction(String type, double amount);
}