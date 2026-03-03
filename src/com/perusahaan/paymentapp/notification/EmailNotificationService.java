package com.perusahaan.paymentapp.notification;

public class EmailNotificationService implements NotificationService {
    @Override
    public void sendReceipt(String email, double amount) {
        System.out.println("Sending receipt to " + email);
    }
}