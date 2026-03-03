package com.perusahaan.paymentapp;

import com.perusahaan.paymentapp.discount.DiscountStrategy;
import com.perusahaan.paymentapp.discount.TieredDiscountStrategy;
import com.perusahaan.paymentapp.logger.ConsoleTransactionLogger;
import com.perusahaan.paymentapp.logger.TransactionLogger;
import com.perusahaan.paymentapp.notification.EmailNotificationService;
import com.perusahaan.paymentapp.notification.NotificationService;
import com.perusahaan.paymentapp.payment.CreditCardPayment;
import com.perusahaan.paymentapp.payment.PayPalPayment;
import com.perusahaan.paymentapp.payment.PaymentStrategy;
import com.perusahaan.paymentapp.processor.PaymentProcessor;

public class Main {
    public static void main(String[] args) {
       
        DiscountStrategy discount = new TieredDiscountStrategy();
        TransactionLogger logger = new ConsoleTransactionLogger();
        NotificationService emailService = new EmailNotificationService();

  
        PaymentProcessor processor = new PaymentProcessor(discount, logger, emailService);

        System.out.println("--- Transaksi 1 ---");

        PaymentStrategy payPal = new PayPalPayment("johndoe@email.com");
        processor.process(payPal, 1200.0, "johndoe@email.com");

        System.out.println("\n--- Transaksi 2 ---");
        
        PaymentStrategy creditCard = new CreditCardPayment("1111-2222-3333-4444");
        processor.process(creditCard, 600.0, "janedoe@email.com");
    }
}