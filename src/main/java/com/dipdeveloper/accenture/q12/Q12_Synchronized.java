package com.dipdeveloper.accenture.q12;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * ============================================================
 * Q12 — synchronized keyword — thread safety
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. What is a race condition?
 *    Two threads read and modify the same variable simultaneously
 *    → unpredictable, incorrect results
 *    Demo: counter incremented by 2 threads → final value is NOT 2000
 *
 * 2. synchronized fixes this by allowing only ONE thread at a time
 *    a) synchronized method   → locks on 'this' object
 *    b) synchronized block    → locks on specified object (more granular)
 *    c) static synchronized   → locks on the Class object
 *
 * 3. Drawbacks of synchronized:
 *    - Performance overhead — thread waits (blocking)
 *    - Risk of deadlock if multiple locks acquired in different order
 *
 * 4. Alternatives:
 *    - volatile → visibility guarantee, no atomicity (for simple flags)
 *    - AtomicInteger, AtomicBoolean → lock-free thread safety (java.util.concurrent.atomic)
 *    - ReentrantLock → more flexible than synchronized (tryLock, timeout)
 *
 * FOLLOW-UP:
 *   "volatile vs synchronized?" → volatile = visibility only, synchronized = visibility + atomicity
 *   "What is a race condition?" → Two threads competing to read-modify-write same variable
 * ============================================================
 */
public class Q12_Synchronized {

    // UNSAFE counter — race condition
    static class UnsafeCounter {
        private int count = 0;
        void increment() { count++; }   // NOT atomic! read-increment-write = 3 ops
        int getCount() { return count; }
    }

    // SAFE — synchronized method
    static class SyncCounter {
        private int count = 0;
        synchronized void increment() { count++; }  // only one thread at a time
        synchronized int getCount() { return count; }
    }

    // SAFE — using AtomicInteger (preferred for simple counters)
    static class AtomicCounter {
        private AtomicInteger count = new AtomicInteger(0);
        void increment() { count.incrementAndGet(); }  // lock-free, CAS operation
        int getCount() { return count.get(); }
    }

    static void runWithThreads(String label, Runnable task) throws InterruptedException {
        Thread[] threads = new Thread[20];
        for (int i = 0; i < 20; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 100; j++) task.run();
            });
        }
        for (Thread t : threads) t.start();
        for (Thread t : threads) t.join();
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("=== UNSAFE — race condition (expected: 2000) ===");
        UnsafeCounter unsafe = new UnsafeCounter();
        runWithThreads("unsafe", unsafe::increment);
        System.out.println("UnsafeCounter result: " + unsafe.getCount()
                + " ← likely NOT 2000 due to race condition!");

        System.out.println("\n=== SAFE — synchronized method (expected: 2000) ===");
        SyncCounter sync = new SyncCounter();
        runWithThreads("sync", sync::increment);
        System.out.println("SyncCounter result: " + sync.getCount() + " ← always 2000 ✅");

        System.out.println("\n=== SAFE — AtomicInteger (expected: 2000, lock-free) ===");
        AtomicCounter atomic = new AtomicCounter();
        runWithThreads("atomic", atomic::increment);
        System.out.println("AtomicCounter result: " + atomic.getCount() + " ← always 2000 ✅");

        System.out.println("\n=== synchronized block — more granular ===");
        Object lock = new Object();
        synchronized (lock) {
            // Only code that NEEDS protection goes here
            // Rest of method runs without locking → better performance
            System.out.println("Inside synchronized block");
        }

        System.out.println("\n=== volatile — visibility only ===");
        System.out.println("volatile ensures all threads see the LATEST value");
        System.out.println("But: volatile++ is still NOT atomic (use AtomicInteger instead)");

        System.out.println("\n=== Summary ===");
        System.out.println("synchronized  → atomicity + visibility, one thread at a time");
        System.out.println("volatile      → visibility only, no atomicity");
        System.out.println("AtomicInteger → lock-free, CAS (compare-and-swap), preferred");
        System.out.println("ReentrantLock → flexible: tryLock(), timeout, fairness");
    }
}
