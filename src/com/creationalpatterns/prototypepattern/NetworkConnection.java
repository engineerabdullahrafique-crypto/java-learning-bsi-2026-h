package com.creationalpatterns.prototypepattern;

public class NetworkConnection implements Cloneable, Runnable{
    private String ip;
    private String data;

    public NetworkConnection(String ip, String data) {
        this.ip = ip;
        this.data = data;
    }

    public String getIp() {
        return ip;
    }

    public String getData() {
        return data;
    }

    @Override
    public String toString() {
        return "NetworkConnection{" +
                "ip='" + ip + '\'' +
                ", data='" + data + '\'' +
                '}';
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public void run() {

    }
}
