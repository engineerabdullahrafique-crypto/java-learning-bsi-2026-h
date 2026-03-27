package com.creationalpatterns.observerpattern;

import java.util.ArrayList;
import java.util.List;

public class YoutubeChannel implements IChannel {
    private List<ISubscriber> subscribers = new ArrayList<>();
    private String latestVideo;

    public List<ISubscriber> getSubscribers() {
        return subscribers;
    }

    public String getLatestVideo() {
        return latestVideo;
    }

    @Override
    public void subscribe(ISubscriber subscriber) {
        subscribers.add(subscriber);
    }

    @Override
    public void unsubscribe(ISubscriber subscriber) {
        subscribers.remove(subscriber);
    }

    @Override
    public void notifySubscriber() {
        for (ISubscriber sub : subscribers) {
            sub.update(latestVideo);
        }
    }

    public void uploadVideo(String tiltle) {
        this.latestVideo = tiltle;
        notifySubscriber();
    }
}
