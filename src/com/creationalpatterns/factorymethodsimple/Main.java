package com.creationalpatterns.factorymethodsimple;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        BurgerFactory factory = new BurgerFactory();
        Burger b1 = factory.createBurger("normalburger", "Normal Burger", 70.0, true);
        Burger b2 = factory.createBurger("zingerburger", "Zinger Burger", 70.0, false);
        System.out.println(b1);
        System.out.println(b2);
        System.out.println("\nUsing Collection");
        List<Burger> listBurgers = new ArrayList<>();
        listBurgers.add(new NormalBurger("Normal Burger", 80.0, true));
        listBurgers.add(new ZingerBurger("Zinger Burger", 90.0, false));
        for (Burger b : listBurgers) {
            System.out.println(b);
        }
    }
}
