package com.creationalpatterns.factorymethod;

public class Main {
    public static void main(String[] args) {
        BurgerFactory king = new KingBurger();
        BurgerFactory macDonalds = new MacDonalds();

        Burger b1 = king.createBurger("normal");
        b1.prepareBurger();

        Burger b2 = macDonalds.createBurger("normal");
        b2.prepareBurger();
    }
}
