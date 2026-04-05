package com.dipdeveloper.accenture.q11;

/**
 * ============================================================
 * Q11 — Thread vs Runnable — multithreading basics
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. Two ways to create a thread:
 *    a) Extend Thread class → override run()
 *    b) Implement Runnable → pass to Thread constructor  ← PREFERRED
 *
 * 2. Why Runnable is BETTER:
 *    - Java has single inheritance — extending Thread blocks extending other classes
 *    - Runnable separates the TASK from the thread mechanism
 *    - Runnable can be reused — pass same Runnable to ExecutorService, Thread, etc.
 *    - Java 8: Runnable is a FunctionalInterface → can use lambda!
 *
 * 3. Thread lifecycle:
 *    NEW → RUNNABLE → RUNNING → BLOCKED/WAITING → TERMINATED
 *
 * 4. start() vs run():
 *    start() → creates new thread, JVM calls run() in new thread
 *    run()   → just a normal method call — runs in CURRENT thread (NOT concurrent!)
 *    Common mistake: calling run() directly instead of start()
 *
 * 5. Java 8+ Executor framework is preferred in real projects over raw Thread
 *
 * FOLLOW-UP:
 *   "What is a daemon thread?" → background thread, JVM exits when only daemons left
 *   "What is thread priority?" → 1 (MIN) to 10 (MAX), default 5 — just a hint to scheduler
 * ============================================================
 */
public class Q11_ThreadVsRunnable {

    // Option 1: Extend Thread (NOT preferred)
    static class MyThread extends Thread {
        @Override
        public void run() {
            System.out.println("MyThread running in: " + Thread.currentThread().getName());
        }
    }

    // Option 2: Implement Runnable (PREFERRED)
    static class MyRunnable implements Runnable {
        @Override
        public void run() {
            System.out.println("MyRunnable running in: " + Thread.currentThread().getName());
            try {
                Thread.sleep(100); // simulate work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("Main thread: " + Thread.currentThread().getName());

        System.out.println("\n=== Option 1: Extend Thread ===");
        MyThread t1 = new MyThread();
        t1.setName("ExtendThread-1");
        t1.start();   // creates new thread and calls run()

        System.out.println("\n=== Option 2: Implement Runnable ===");
        Thread t2 = new Thread(new MyRunnable(), "RunnableThread-1");
        t2.start();

        System.out.println("\n=== Option 3: Lambda (Java 8) — cleanest ===");
        Thread t3 = new Thread(() ->
            System.out.println("Lambda thread: " + Thread.currentThread().getName()),
            "LambdaThread-1"
        );
        t3.start();

        System.out.println("\n=== WRONG: calling run() directly — not concurrent! ===");
        Thread t4 = new Thread(() -> System.out.println("This runs in: "
                + Thread.currentThread().getName()), "NotStarted");
        t4.run();   // ← runs in MAIN thread, not concurrent! Always use start()

        // Wait for threads to finish
        t1.join(); t2.join(); t3.join();

        System.out.println("\n=== Thread states (lifecycle) ===");
        System.out.println("NEW → RUNNABLE → RUNNING → BLOCKED/WAITING → TERMINATED");

        System.out.println("\n=== Summary ===");
        System.out.println("Runnable preferred — no single inheritance constraint");
        System.out.println("start() → new thread | run() → same thread (mistake!)");
        System.out.println("Java 8: Runnable is @FunctionalInterface → use lambda");
        System.out.println("Production: use ExecutorService, not raw Thread");
    }
}
