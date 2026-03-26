package com.creationalpatterns.proxypattern;

public class ProxyVideo implements Video{
    private String name;
    private RealVideo realVideo;

    public ProxyVideo(String name) {
        this.name = name;
    }

    @Override
    public void playVideo() {
        if(realVideo==null){
            realVideo = new RealVideo("Server",name);
        }
        realVideo.playVideo();
    }
}
