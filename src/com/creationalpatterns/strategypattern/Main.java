package com.creationalpatterns.strategypattern;

public class Main {
    public static void main(String[] args) {
        System.out.println("Strategy Design Pattern");
        ShoppingCart cart1=new ShoppingCart(new EasyPaisaPaymentStrategy());
        cart1.checkout(1500);

        ShoppingCart cart2=new ShoppingCart(new CreditCardPaymentStrategy());
        cart2.checkout(234);
    }
}
