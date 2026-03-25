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

    }
}
