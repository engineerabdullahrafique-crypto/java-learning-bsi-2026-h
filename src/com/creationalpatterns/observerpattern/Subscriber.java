package com.creationalpatterns.observerpattern;

public class Subscriber implements ISubscriber{
    private String subscriberName;

    public Subscriber(String subscriberName) {
        this.subscriberName = subscriberName;
    }

    @Override
    public void update(String message) {
        System.out.println(subscriberName + " got notification: New video -> " + message);
    }
}
