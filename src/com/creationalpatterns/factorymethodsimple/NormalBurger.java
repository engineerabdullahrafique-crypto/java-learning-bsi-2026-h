package com.creationalpatterns.factorymethodsimple;

public class NormalBurger implements Burger {
    private String name;
    private double price;
    private boolean ketchup;

    public NormalBurger(String name, double price, boolean ketchup) {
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
        System.out.println("From NormalBurger Class");
        if (ketchup) {
            System.out.println(name + " Is Prepared" + " With Ketchup" + " And Price Is: " + price);
        } else {
            System.out.println(name + " Is Prepared" + " Without Ketchup" + " And Price Is: " + price);
        }
    }

    @Override
    public String toString() {
        return name + " Price Is: " + price +
                (ketchup ? " With Ketchup" : " Without Ketchup");
    }
}
