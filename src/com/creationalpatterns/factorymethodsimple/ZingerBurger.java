package com.creationalpatterns.factorymethodsimple;

public class ZingerBurger implements Burger {
    private String name;
    private double price;
    private boolean ketchup;

    public ZingerBurger(String name, double price, boolean ketchup) {
        this.name = name;
        this.price = price;
        this.ketchup = ketchup;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isKetchup() {
        return ketchup;
    }

    public void setKetchup(boolean ketchup) {
        this.ketchup = ketchup;
    }

    @Override
    public void prepareBurger() {
        System.out.println("From ZingerBurger Class");
        if (ketchup) {
            System.out.println("Zinger Burger With Ketchup");
        } else {
            System.out.println("Zinger Burger Without Ketchup");
        }
    }

    @Override
    public String toString() {
        return name + " Price Is: " + price +
                (ketchup ? " With Ketchup" : " Without Ketchup");
    }
}
