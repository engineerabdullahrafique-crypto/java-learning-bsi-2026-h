package com.creationalpatterns.factorymethodsimple;

public class BurgerFactory {
    public Burger createBurger(String type, String name, double price, boolean ketchup) {
        if (type.equalsIgnoreCase("NormalBurger")) {
            return new NormalBurger(name, price, ketchup);
        } else if (type.equalsIgnoreCase("ZingerBurger")) {
            return new ZingerBurger(name, price, ketchup);
        } else {
            return null;
        }
    }
}
