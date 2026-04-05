package com.dipdeveloper.accenture.q01;

/**
 * ============================================================
 * Q01 — Why is String immutable in Java?
 * ============================================================
 *
 * SPEAKING POINTS (frame in your own words):
 *
 * 1. String is immutable = once created, its value CANNOT change
 *    - The class is marked 'final' → cannot be subclassed
 *    - The internal char[] is private + final → no way to modify it
 *
 * 2. WHY made immutable? Four reasons:
 *    a) String Pool — same literal reused safely by multiple refs
 *    b) Thread-safe — immutable = safe to share across threads, no sync needed
 *    c) Hashcode caching — String caches its hashCode (safe because value never changes)
 *    d) Security — class names, DB URLs, network connections use String; mutation = vulnerability
 *
 * 3. What happens when you "modify" a String?
 *    → A NEW String object is created. Original is untouched.
 *    → Show with the demo below — s1 is still "Hello" after concat
 *
 * 4. If you need frequent modifications → use StringBuilder (not thread-safe, fast)
 *    or StringBuffer (thread-safe, slower)
 *
 * FOLLOW-UP they may ask:
 *   "Is StringBuilder immutable?" → No, it's mutable
 *   "Why is String final?" → Prevents subclass from breaking immutability contract
 * ============================================================
 */
public class Q01_StringImmutability {

    public static void main(String[] args) {

        // Demo 1: String value never changes — new object created instead
        String s1 = "Hello";
        String s2 = s1.concat(" Accenture");   // creates NEW object, s1 untouched

        System.out.println("s1 = " + s1);      // Hello     ← unchanged
        System.out.println("s2 = " + s2);      // Hello Accenture

        // Demo 2: Same literal → same object in pool (immutability enables this)
        String a = "Java";
        String b = "Java";
        System.out.println("\na == b (same pool ref): " + (a == b));    // true

        // Demo 3: StringBuilder is MUTABLE — compare
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" Accenture");               // modifies SAME object
        System.out.println("\nStringBuilder: " + sb);   // Hello Accenture (same object)

        // Demo 4: String + in loop = BAD (creates many temp objects)
        System.out.println("\n--- Performance: String concat in loop ---");
        long start = System.currentTimeMillis();
        String result = "";
        for (int i = 0; i < 10_000; i++) {
            result += i;                       // creates 10,000 temp String objects!
        }
        System.out.println("String concat: " + (System.currentTimeMillis() - start) + "ms");

        start = System.currentTimeMillis();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < 10_000; i++) {
            sb2.append(i);                     // modifies same object — fast
        }
        System.out.println("StringBuilder:  " + (System.currentTimeMillis() - start) + "ms");

        System.out.println("\n--- Summary ---");
        System.out.println("String     → immutable → new object on every change");
        System.out.println("StringBuilder → mutable, fast, NOT thread-safe");
        System.out.println("StringBuffer  → mutable, slower, thread-safe");
    }
}
