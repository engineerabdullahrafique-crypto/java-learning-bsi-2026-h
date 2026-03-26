package com.creationalpatterns.singletonpattern;

public class Main {
    public static void main(String[] args) {
        PrintQueue pq1= PrintQueue.getInstace();
        PrintQueue pq2= PrintQueue.getInstace();
        pq1.addJob("Billion");
        pq2.addJob("Dollars");
        System.out.println(pq1.processJob());
        System.out.println(pq2.processJob());

        System.out.println(pq1==pq2);
    }
}
