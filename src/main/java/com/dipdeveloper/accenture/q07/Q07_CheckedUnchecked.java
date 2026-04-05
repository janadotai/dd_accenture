package com.dipdeveloper.accenture.q07;

import java.io.FileReader;
import java.io.IOException;

/**
 * ============================================================
 * Q07 — Checked vs Unchecked Exceptions
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. Exception hierarchy:
 *    Throwable
 *    ├── Error (JVM errors — OutOfMemoryError, StackOverflowError — don't catch)
 *    └── Exception
 *        ├── Checked Exception (compile-time — must handle or declare)
 *        └── RuntimeException (unchecked — detected at runtime)
 *
 * 2. CHECKED exceptions:
 *    - Compiler FORCES you to handle them (try-catch or throws declaration)
 *    - Represent recoverable conditions — IO failure, DB connection, file not found
 *    - Examples: IOException, SQLException, FileNotFoundException
 *
 * 3. UNCHECKED (RuntimeException):
 *    - NOT forced by compiler — your code logic is responsible
 *    - Represent programming mistakes
 *    - Examples: NullPointerException, ArrayIndexOutOfBoundsException,
 *                ClassCastException, ArithmeticException, IllegalArgumentException
 *
 * 4. In Spring Boot:
 *    - Custom exceptions extend RuntimeException (unchecked) → cleaner service code
 *    - @ControllerAdvice catches them globally
 *
 * FOLLOW-UP:
 *   "Can you catch Error?" → You can, but you shouldn't
 *   "What is multi-catch?" → catch (IOException | SQLException e) — Java 7+
 * ============================================================
 */
public class Q07_CheckedUnchecked {

    // Custom checked exception
    static class DatabaseException extends Exception {
        DatabaseException(String msg) { super(msg); }
    }

    // Custom unchecked exception (Spring Boot style)
    static class UserNotFoundException extends RuntimeException {
        UserNotFoundException(String msg) { super(msg); }
    }

    // Method MUST declare checked exception
    static void readFile(String path) throws IOException {
        FileReader reader = new FileReader(path); // IOException is checked
    }

    // Custom checked — must handle or declare
    static void connectDB() throws DatabaseException {
        throw new DatabaseException("Cannot connect to DB");
    }

    // Unchecked — no declaration needed
    static String findUser(int id) {
        if (id <= 0) throw new UserNotFoundException("User not found: " + id);
        return "User_" + id;
    }

    public static void main(String[] args) {

        System.out.println("=== Checked Exception — must handle ===");
        try {
            connectDB();
        } catch (DatabaseException e) {
            System.out.println("Caught checked: " + e.getMessage());
        }

        System.out.println("\n=== Unchecked Exception — runtime ===");
        try {
            findUser(-1);
        } catch (UserNotFoundException e) {
            System.out.println("Caught unchecked: " + e.getMessage());
        }

        System.out.println("\n=== Common unchecked examples ===");
        // NullPointerException
        try {
            String s = null;
            s.length();
        } catch (NullPointerException e) {
            System.out.println("NullPointerException caught");
        }

        // ArrayIndexOutOfBoundsException
        try {
            int[] arr = {1, 2, 3};
            int x = arr[5];
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException caught");
        }

        // ArithmeticException
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }

        // Multi-catch (Java 7+)
        try {
            String s = null;
            int x = Integer.parseInt(s);
        } catch (NullPointerException | NumberFormatException e) {
            System.out.println("Multi-catch: " + e.getClass().getSimpleName());
        }

        System.out.println("\n=== Summary ===");
        System.out.println("Checked   → extends Exception     → compiler forces handling");
        System.out.println("Unchecked → extends RuntimeException → no forced handling");
        System.out.println("Error     → JVM level              → do not catch");
    }
}
