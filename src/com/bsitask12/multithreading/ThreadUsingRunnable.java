package com.bsitask12.multithreading;

public class ThreadUsingRunnable implements Runnable {

    @Override
    public void run() {
        System.out.println("Thread Using Runnable Interface");
        for (int i = 0; i < 5; i++) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println(Thread.currentThread().getName() + " Count " + i);
        }
    }
}
