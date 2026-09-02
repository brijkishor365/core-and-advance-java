package com.qburst;

public class RunnableVsCallable {
    public static void main(String[] args) {
        Runnable task = () -> {
            System.out.println("Running task");
        };
        
    }
}
