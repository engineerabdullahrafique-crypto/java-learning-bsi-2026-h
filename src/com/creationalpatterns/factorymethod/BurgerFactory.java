package com.creationalpatterns.factorymethod;

abstract public class BurgerFactory {
    protected abstract Burger createBurger(String type);

    public Burger orderBurger(String type) {
        Burger burger = createBurger(type);
        burger.prepareBurger();
        return burger;
    }
}
