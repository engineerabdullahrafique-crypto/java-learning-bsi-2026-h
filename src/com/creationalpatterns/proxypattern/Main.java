package com.creationalpatterns.proxypattern;

public class Main {
    public static void main(String[] args){
        Video video1=new ProxyVideo("Netflix");
        video1.playVideo();
    }
}
