package com.creationalpatterns.factorymethod;

public class KingBurger extends BurgerFactory{

    @Override
    protected Burger createBurger(String type) {
        if(type.equals("normal")){
            return new NormalBurger("King Normal Burger",56,true);
        }
        return null;
    }
}
