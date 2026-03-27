package com.creationalpatterns.observerpattern;

public class Main {
    public static void main(String[] args) {
        YoutubeChannel youtubeChannel=new YoutubeChannel();
        ISubscriber subscriber1 = new Subscriber("ab");
        ISubscriber subscriber2 = new Subscriber("robert");

        youtubeChannel.subscribe(subscriber1);
        youtubeChannel.subscribe(subscriber2);

        youtubeChannel.uploadVideo("Ultimate Java Course");

    }
}
