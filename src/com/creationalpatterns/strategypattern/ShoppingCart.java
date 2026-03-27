package com.creationalpatterns.strategypattern;

public class ShoppingCart {
    private PaymentStrategy p;

    public ShoppingCart(PaymentStrategy p) {
        this.p = p;
    }

    public void checkout(double amount){
        p.payNow(amount);
        System.out.println("Paid "+amount);
    }
}
