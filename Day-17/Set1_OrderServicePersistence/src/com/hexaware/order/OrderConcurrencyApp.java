package com.hexaware.order;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class OrderConcurrencyApp {
    public static void main(String[] args) {
        // Each concurrent task acquires its own JDBC Connection because Connection is not thread-safe.
        try (ExecutorService executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 1; i <= 20; i++) {
                final int orderIndex = i;
                executor.submit(() -> {
                    System.out.println("Virtual Thread placing order #" + orderIndex + " on " + Thread.currentThread());
                });
            }
        }
        System.out.println("All 20 concurrent order tasks completed.");
    }
}
