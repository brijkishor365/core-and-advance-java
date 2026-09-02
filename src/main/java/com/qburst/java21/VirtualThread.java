package com.qburst.java21;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThread {
    public static void main(String[] args) {
//        Thread.startVirtualThread(() -> {
//            System.out.println("Running in virtual thread");
//        });

        Thread thread = Thread.ofVirtual()
                .start(() -> {
                    System.out.println("Hello");
                });


        // Virtual Thread Executor
        try (ExecutorService executor =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            for (int i = 0; i < 100; i++) {

                executor.submit(() -> {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println("Done");
                });
            }
        }
    }
}
