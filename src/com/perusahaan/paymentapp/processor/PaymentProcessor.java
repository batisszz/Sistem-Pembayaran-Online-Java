package com.perusahaan.paymentapp.processor;

import com.perusahaan.paymentapp.discount.DiscountStrategy;
import com.perusahaan.paymentapp.logger.TransactionLogger;
import com.perusahaan.paymentapp.notification.NotificationService;
import com.perusahaan.paymentapp.payment.PaymentStrategy;

public class PaymentProcessor {
    private DiscountStrategy discountStrategy;
    private TransactionLogger logger;
    private NotificationService notificationService;

    public PaymentProcessor(DiscountStrategy discountStrategy, 
                            TransactionLogger logger, 
                            NotificationService notificationService) {
        this.discountStrategy = discountStrategy;
        this.logger = logger;
        this.notificationService = notificationService;
    }

    public void process(PaymentStrategy paymentMethod, double amount, String customerContact) {
        double finalAmount = discountStrategy.applyDiscount(amount);
        
        paymentMethod.processPayment(finalAmount);
        
        logger.logTransaction(paymentMethod.getPaymentType(), finalAmount);
        
        notificationService.sendReceipt(customerContact, finalAmount);
    }
}