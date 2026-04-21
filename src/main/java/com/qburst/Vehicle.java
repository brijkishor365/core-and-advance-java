package com.qburst;

public interface Vehicle {

    public void start();

    public void stop();

    default void status() {
        System.out.println("Car status check done");
    }

    static int increaseSpeed(int speed) {
        return speed;
    }
}
