package com.dipdeveloper.accenture.q08;

/**
 * ============================================================
 * Q08 — final vs finally vs finalize
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. final — KEYWORD (restricts modification)
 *    - final variable  → value cannot be changed (constant)
 *    - final method    → cannot be overridden in subclass
 *    - final class     → cannot be extended (e.g. String, Integer are final)
 *
 * 2. finally — BLOCK (always executes)
 *    - Part of try-catch-finally
 *    - Runs whether exception occurred OR NOT
 *    - Use for: closing connections, releasing resources
 *    - Replaced mostly by try-with-resources in Java 7+
 *    - EXCEPTION: finally does NOT run if System.exit() is called
 *
 * 3. finalize — METHOD (deprecated in Java 9, removed concept)
 *    - Called by GC BEFORE garbage collecting an object
 *    - Unreliable — no guarantee WHEN (or IF) it runs
 *    - Do NOT use in production — use try-with-resources or AutoCloseable instead
 *
 * TRICKY QUESTION — What if finally has a return statement?
 *    → finally return OVERRIDES the try/catch return! (see demo)
 *
 * FOLLOW-UP:
 *   "Can finally block suppress an exception?" → Yes, if it throws — original exception lost
 *   "Is String final?" → Yes — that's why it can't be subclassed
 * ============================================================
 */
public class Q08_FinalFinallyFinalize {

    // final class — cannot extend
    static final class Constants {
        static final double PI = 3.14159;  // final variable — cannot reassign
    }

    // final method — cannot override
    static class Parent {
        final void display() {
            System.out.println("Parent.display() — cannot be overridden");
        }
    }

    static class Child extends Parent {
        // @Override void display() {}  // ← compile error if uncommented!
    }

    // Method demonstrating finally behavior
    static int riskyMethod(boolean throwEx) {
        try {
            if (throwEx) throw new RuntimeException("Something went wrong");
            System.out.println("try block ran");
            return 1;
        } catch (RuntimeException e) {
            System.out.println("catch block: " + e.getMessage());
            return 2;
        } finally {
            System.out.println("finally ALWAYS runs!");
            // return 3;  // ← if uncommented, always returns 3 regardless!
        }
    }

    // finalize (deprecated — show but discourage)
    @SuppressWarnings("deprecation")
    static class OldResource {
        @Override
        protected void finalize() throws Throwable {
            System.out.println("finalize() called by GC — unreliable, avoid!");
        }
    }

    public static void main(String[] args) {

        System.out.println("=== final variable ===");
        final int MAX = 100;
        // MAX = 200;  // ← compile error
        System.out.println("final MAX = " + MAX);

        System.out.println("\n=== final class/method ===");
        System.out.println("String is final — that's why you can't extend it");
        Constants c = new Constants();
        System.out.println("PI = " + Constants.PI);

        System.out.println("\n=== finally — no exception ===");
        int result = riskyMethod(false);
        System.out.println("Result: " + result);

        System.out.println("\n=== finally — with exception ===");
        result = riskyMethod(true);
        System.out.println("Result: " + result);

        System.out.println("\n=== try-with-resources (modern finally replacement) ===");
        // AutoCloseable is the modern way — close() called automatically
        System.out.println("Use try-with-resources for DB/IO — cleaner than finally");
        System.out.println("try (Connection conn = ...) { } ← close() auto-called");

        System.out.println("\n=== Summary ===");
        System.out.println("final     → restrict: variable/method/class modification");
        System.out.println("finally   → always executes after try-catch");
        System.out.println("finalize  → deprecated GC callback — DO NOT USE");
    }
}
