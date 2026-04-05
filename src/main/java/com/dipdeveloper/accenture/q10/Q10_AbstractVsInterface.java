package com.dipdeveloper.accenture.q10;

/**
 * ============================================================
 * Q10 — Abstract Class vs Interface
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. Abstract Class:
 *    - Can have BOTH abstract AND concrete methods
 *    - Can have instance variables (state)
 *    - Can have constructor
 *    - A class can extend ONLY ONE abstract class (single inheritance)
 *    - Use when: subclasses SHARE some common behavior (code reuse via inheritance)
 *
 * 2. Interface:
 *    - Before Java 8: only abstract methods (no body)
 *    - Java 8+: can have default methods (with body) and static methods
 *    - Java 9+: can have private methods
 *    - NO instance variables (only public static final constants)
 *    - A class can implement MULTIPLE interfaces
 *    - Use when: defining a CONTRACT, multiple inheritance of type
 *
 * 3. The KEY question: "When to use which?"
 *    Abstract class → IS-A relationship + shared code (e.g. Animal → Dog/Cat share eat())
 *    Interface      → CAN-DO capability (e.g. Flyable, Serializable, Runnable)
 *
 * 4. Java 8 change: interfaces now have default methods → blurred the line
 *    But abstract class can still have state (instance variables) — interfaces cannot
 *
 * FOLLOW-UP:
 *   "Can abstract class have constructor?" → Yes! (called from subclass via super())
 *   "Can we instantiate abstract class?" → No
 *   "Can interface extend another interface?" → Yes (multiple)
 * ============================================================
 */
public class Q10_AbstractVsInterface {

    // Abstract class — shared state + behavior
    abstract static class Vehicle {
        String brand;           // instance variable ← interface can't have this
        int speed;

        Vehicle(String brand) {  // constructor ← interface can't have this
            this.brand = brand;
        }

        abstract void fuelType();   // subclass MUST implement

        void startEngine() {        // shared concrete method
            System.out.println(brand + " engine started (vroom!)");
        }
    }

    // Interfaces — define capabilities (CAN-DO)
    interface Electric {
        void charge();
        default void showBatteryStatus() {  // Java 8 default method
            System.out.println("Battery at 80%");
        }
    }

    interface GPS {
        void navigate(String destination);
    }

    // Concrete class — extends ONE abstract class, implements MULTIPLE interfaces
    static class Tesla extends Vehicle implements Electric, GPS {

        Tesla() { super("Tesla"); }

        @Override
        public void fuelType() {
            System.out.println(brand + " fuel type: Electric");
        }

        @Override
        public void charge() {
            System.out.println(brand + " charging...");
        }

        @Override
        public void navigate(String dest) {
            System.out.println(brand + " navigating to: " + dest);
        }
    }

    static class PetrolCar extends Vehicle {
        PetrolCar(String brand) { super(brand); }

        @Override
        public void fuelType() {
            System.out.println(brand + " fuel type: Petrol");
        }
    }

    public static void main(String[] args) {

        System.out.println("=== Abstract class — shared behavior ===");
        Tesla tesla = new Tesla();
        tesla.startEngine();    // inherited from Vehicle
        tesla.fuelType();       // overridden in Tesla
        tesla.charge();         // from Electric interface
        tesla.showBatteryStatus(); // default method from Electric
        tesla.navigate("Hyderabad"); // from GPS interface

        System.out.println();
        PetrolCar car = new PetrolCar("Honda");
        car.startEngine();
        car.fuelType();

        System.out.println("\n=== Key Differences ===");
        System.out.println("Abstract class → state (vars) + partial implementation");
        System.out.println("Interface      → contract, no state, multiple impl");
        System.out.println("Extends 1 abstract class + implements N interfaces");
        System.out.println("Abstract = IS-A | Interface = CAN-DO");
        System.out.println("Java 8: interface can have default + static methods");
    }
}
