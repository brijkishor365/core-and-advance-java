package com.qburst;

public class SkodaCar extends Car {
    public static void main(String[] args) {
        Car car1 = new Car();

        car1.status();
        car1.start();
        car1.start();

        int speedIncreased = Vehicle.increaseSpeed(5);
        System.out.println("Speed Increased to: " + speedIncreased);
    }
}
