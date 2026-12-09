package com.hexaware.bank;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicLong;

public class BankConcurrencyApp {
    private static long unsafeBalance = 0;
    private static long syncBalance = 0;
    private static final AtomicLong atomicBalance = new AtomicLong(0);
    private static final ConcurrentHashMap<String, Long> accountCache = new ConcurrentHashMap<>();

    public static synchronized void addSync(long amt) { syncBalance += amt; }

    public static void main(String[] args) throws InterruptedException {
        int threads = 100;
        int increments = 1000;
        try (ExecutorService pool = Executors.newFixedThreadPool(16)) {
            for (int i = 0; i < threads; i++) {
                pool.submit(() -> {
                    for (int j = 0; j < increments; j++) {
                        unsafeBalance++;
                        addSync(1);
                        atomicBalance.incrementAndGet();
                    }
                });
            }
        }
        System.out.println("Expected Balance: " + (threads * increments));
        System.out.println("Unsafe Balance (Race Condition): " + unsafeBalance);
        System.out.println("Synchronized Balance: " + syncBalance);
        System.out.println("AtomicLong Balance: " + atomicBalance.get());

        // Virtual threads vs Platform threads for 10,000 simulated I/O tasks
        long startV = System.currentTimeMillis();
        try (ExecutorService vPool = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < 10_000; i++) {
                vPool.submit(() -> {
                    try { Thread.sleep(5); } catch (InterruptedException ignored) {}
                });
            }
        }
        System.out.println("10,000 Virtual Thread I/O tasks finished in: " + (System.currentTimeMillis() - startV) + " ms");

        accountCache.put("ACC-101", 50000L);
        System.out.println("ConcurrentHashMap lookup ACC-101: " + accountCache.get("ACC-101"));
    }
}
