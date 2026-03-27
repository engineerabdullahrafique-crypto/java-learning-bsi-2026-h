package com.creationalpatterns.strategypattern;

public class CreditCardPaymentStrategy implements PaymentStrategy {
    @Override
    public void payNow(double amount) {
        System.out.println("Paid " + amount + " Using Credit Card");
    }
}
