package com.creationalpatterns.prototypepattern;

public class Main {
    public static void main(String[] args) {
        NetworkConnection nc1 = new NetworkConnection("192.168.2.2", "data");
        System.out.println(nc1);
        NetworkConnection nc2;
        try {
            nc2 = (NetworkConnection) nc1.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        System.out.println(nc2);
        System.out.println("\nShallow Vs Deep Clonning");
        BookShop shop1 = new BookShop();
        shop1.setShopName("A1");
        shop1.loadData();

        System.out.println();
//      BookShop shop2=new BookShop();
        BookShop shop2 = null;
        try {
            shop2 = shop1.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        shop1.getBooks().remove(2);
        shop2.setShopName("A2");
        System.out.println(shop1);
        System.out.println(shop2);

    }
}
