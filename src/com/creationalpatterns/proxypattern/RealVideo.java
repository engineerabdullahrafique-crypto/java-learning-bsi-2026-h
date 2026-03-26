package com.creationalpatterns.proxypattern;

public class RealVideo implements Video {
    private String path;
    private String name;

    public RealVideo(String path, String name) {
        this.path = path;
        this.name = name;
        loadVideo();
    }

    @Override
    public void playVideo() {
        System.out.println("playing video on " + name);
    }

    public void loadVideo() {
        System.out.println("load video from server " + name);
    }

    public String getPath() {
        return path;
    }

    public String getName() {
        return name;
    }
}
