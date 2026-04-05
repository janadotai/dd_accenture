package com.dipdeveloper.accenture.q03;

/**
 * ============================================================
 * Q03 — String Pool — How it works, intern(), new String()
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. String Pool = a special area in Heap memory (PermGen before Java 8, Heap after)
 *    When you write: String s = "hello" → JVM checks pool first
 *    If "hello" already exists → return same reference (no new object!)
 *    If not → create new string IN pool
 *
 * 2. new String("hello") → ALWAYS creates a new object in Heap (OUTSIDE pool)
 *    That's why == returns false when comparing with pool string
 *
 * 3. intern() → manually puts a String into pool (or returns existing pool ref)
 *    Use case: memory optimization when you have many duplicate strings
 *
 * 4. Why does pool exist?
 *    Strings are used everywhere — class names, method names, keys
 *    Pool avoids creating duplicate objects → saves memory
 *    Safe because String is immutable — sharing refs is safe
 *
 * FOLLOW-UP:
 *   "What is String interning?" → intern() adds to pool or returns existing ref
 *   "Is String pool in heap or stack?" → Heap (since Java 7+)
 * ============================================================
 */
public class Q03_StringPool {

    public static void main(String[] args) {

        System.out.println("=== String Literals → Pool ===");
        String s1 = "hello";    // goes into pool
        String s2 = "hello";    // reuses SAME pool reference
        String s3 = "world";

        System.out.println("s1 == s2 (both literals)  : " + (s1 == s2)); // true — same ref!
        System.out.println("s1 == s3                  : " + (s1 == s3)); // false

        System.out.println("\n=== new String() → Heap, OUTSIDE pool ===");
        String s4 = new String("hello");  // NEW object in heap, outside pool
        String s5 = new String("hello");  // ANOTHER new object

        System.out.println("s1 == s4 (literal vs new) : " + (s1 == s4)); // false — diff locations
        System.out.println("s4 == s5 (both new)       : " + (s4 == s5)); // false — diff objects
        System.out.println("s1.equals(s4)             : " + s1.equals(s4)); // true — same content

        System.out.println("\n=== intern() → force into pool ===");
        String s6 = new String("hello").intern(); // intern puts it in pool (or returns existing)
        System.out.println("s1 == s6 (s6 interned)    : " + (s1 == s6)); // true — same pool ref!

        System.out.println("\n=== Compile-time constant folding ===");
        String s7 = "hel" + "lo";    // compiler combines at compile time → pool ref
        System.out.println("s1 == s7 (constant fold)  : " + (s1 == s7)); // true

        String part = "hel";
        String s8 = part + "lo";     // runtime concat → new heap object
        System.out.println("s1 == s8 (runtime concat) : " + (s1 == s8)); // false

        System.out.println("\n=== Summary ===");
        System.out.println("\"hello\"          → pool (shared reference)");
        System.out.println("new String(\"hello\") → heap (new object always)");
        System.out.println(".intern()         → returns pool reference");
        System.out.println("Always use .equals() for content comparison!");
    }
}
