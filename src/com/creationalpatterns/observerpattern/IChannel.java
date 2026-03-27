package com.creationalpatterns.observerpattern;

public interface IChannel {
    void subscribe(ISubscriber object);
    void unsubscribe(ISubscriber object);
    void notifySubscriber();
}
