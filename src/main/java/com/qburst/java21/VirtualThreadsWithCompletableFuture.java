package com.qburst.java21;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VirtualThreadsWithCompletableFuture {
    public static void main(String[] args) {
        try (ExecutorService executor =
                     Executors.newVirtualThreadPerTaskExecutor()) {

            CompletableFuture<String> future =
                    CompletableFuture.supplyAsync(
                            () -> callExternalService(),
                            executor
                    );

            String result = future.join();
        }
    }

    private static String callExternalService() {

        System.out.println("VirtualThreadsWithCompletableFuture ...");
        return "";
    }
}
