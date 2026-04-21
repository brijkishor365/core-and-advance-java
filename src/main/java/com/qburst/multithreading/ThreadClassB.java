package com.qburst.multithreading;

public class ThreadClassB extends Thread {

    public void run() {
        for (int i = 0; i < 100; i++) {
            System.out.println("Hi! I'm thread B.");

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
