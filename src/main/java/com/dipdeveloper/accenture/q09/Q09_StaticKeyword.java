package com.dipdeveloper.accenture.q09;

/**
 * ============================================================
 * Q09 — static keyword — variables, methods, blocks, nested class
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. static = belongs to the CLASS, not to any instance
 *    One copy shared across ALL objects
 *
 * 2. static variable (class variable)
 *    - Shared by all instances — changing it affects all
 *    - Use for: counters, constants (with final), shared config
 *
 * 3. static method
 *    - Can be called WITHOUT creating an object: ClassName.method()
 *    - CANNOT access instance variables or call instance methods
 *    - CANNOT use 'this' or 'super'
 *    - Cannot be overridden (only hidden in subclass)
 *    - Examples: Math.sqrt(), Collections.sort(), Integer.parseInt()
 *
 * 4. static block
 *    - Runs ONCE when the class is loaded into memory
 *    - Before any constructor or method
 *    - Use for: heavy one-time initialization (DB driver, config load)
 *
 * 5. static nested class
 *    - Can exist without outer class instance
 *    - Cannot access outer class instance members directly
 *
 * FOLLOW-UP:
 *   "Can we override static method?" → NO — it gets HIDDEN, not overridden
 *   "When does static block run?" → Once, when class is first loaded by ClassLoader
 * ============================================================
 */
public class Q09_StaticKeyword {

    // static variable — shared by ALL instances
    static int objectCount = 0;

    String name;

    // static block — runs ONCE when class loads
    static {
        System.out.println("[static block] Q09_StaticKeyword class loaded!");
        // Use for: load config, register JDBC drivers, initialize static maps
    }

    Q09_StaticKeyword(String name) {
        this.name = name;
        objectCount++;   // each new object increments the shared counter
    }

    // static method — no instance needed
    static int add(int a, int b) {
        return a + b;
        // System.out.println(name); // ← compile error! can't access instance var
    }

    // instance method
    void show() {
        System.out.println("Name: " + name + " | Total objects: " + objectCount);
    }

    // static nested class
    static class Config {
        static final String APP_NAME = "DipDeveloperApp";
        static int getPort() { return 8080; }
    }

    public static void main(String[] args) {

        System.out.println("\n=== static variable — shared counter ===");
        Q09_StaticKeyword obj1 = new Q09_StaticKeyword("Dip");
        Q09_StaticKeyword obj2 = new Q09_StaticKeyword("Alice");
        Q09_StaticKeyword obj3 = new Q09_StaticKeyword("Bob");

        obj1.show();  // objectCount = 3 for all
        obj2.show();  // objectCount = 3
        obj3.show();  // objectCount = 3

        System.out.println("\n=== static method — call without object ===");
        System.out.println("add(5, 3) = " + Q09_StaticKeyword.add(5, 3));
        System.out.println("Math.sqrt(16) = " + Math.sqrt(16));  // Math methods are static
        System.out.println("Integer.parseInt('42') = " + Integer.parseInt("42"));

        System.out.println("\n=== static vs instance method — hiding (not overriding) ===");
        // Static methods are bound at compile time (early binding)
        // Instance methods are bound at runtime (late binding / polymorphism)

        System.out.println("\n=== static nested class ===");
        Config config = new Config();  // no outer class instance needed
        System.out.println("App: " + Config.APP_NAME + " Port: " + Config.getPort());

        System.out.println("\n=== Summary ===");
        System.out.println("static variable → one copy, shared by all instances");
        System.out.println("static method   → call via ClassName.method(), no 'this'");
        System.out.println("static block    → runs once on class load");
        System.out.println("static nested   → doesn't need outer class instance");
    }
}
