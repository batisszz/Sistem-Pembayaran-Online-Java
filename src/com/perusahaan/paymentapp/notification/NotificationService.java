package com.perusahaan.paymentapp.notification;

public interface NotificationService {
    void sendReceipt(String contactDetails, double amount);
}