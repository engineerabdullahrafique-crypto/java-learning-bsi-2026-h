package com.creationalpatterns.strategypattern;

public class EasyPaisaPaymentStrategy implements PaymentStrategy {
    @Override
    public void payNow(double amount) {
        System.out.println("Paid " + amount + " Using Easypaisa Account");
    }
}
