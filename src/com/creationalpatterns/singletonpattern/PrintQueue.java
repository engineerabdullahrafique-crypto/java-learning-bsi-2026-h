package com.creationalpatterns.singletonpattern;

import java.util.LinkedList;
import java.util.Queue;

public class PrintQueue {
    private static PrintQueue instace;
    private Queue<String> jobs;

    private PrintQueue() {
        jobs = new LinkedList<>();
    }

    public static PrintQueue getInstace() {
        if (instace == null) {
            instace = new PrintQueue();
            return instace;
        } else {
            return instace;
        }
    }

    public void addJob(String job) {
        jobs.add(job);
    }

    public String processJob() {
        return jobs.poll();
    }
}
