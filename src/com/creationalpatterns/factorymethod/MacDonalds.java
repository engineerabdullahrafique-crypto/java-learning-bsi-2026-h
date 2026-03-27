package com.creationalpatterns.factorymethod;

public class MacDonalds extends BurgerFactory {
    @Override
    protected Burger createBurger(String type) {
        if (type.equals("normal")) {
            return new NormalBurger("MacDonalds Normal Burger", 56, true);
        }
        return null;
    }

}
