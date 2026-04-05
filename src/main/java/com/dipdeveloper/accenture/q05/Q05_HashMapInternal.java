package com.dipdeveloper.accenture.q05;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

/**
 * ============================================================
 * Q05 — HashMap Internal Working
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. Structure: array of "buckets" (Node[16] default capacity)
 *
 * 2. How put(key, value) works — step by step:
 *    Step 1: key.hashCode() → raw hash number
 *    Step 2: hash(h) = h ^ (h >>> 16) → spread bits to reduce collisions
 *    Step 3: index = hash & (n-1) → which bucket (n = array size)
 *    Step 4: bucket empty? → store Node directly
 *    Step 5: bucket has nodes? → key.equals() check:
 *              - equals=true → UPDATE value (same key)
 *              - equals=false → ADD to chain (COLLISION — different key, same bucket)
 *    Step 6: chain length > 8 → convert to Red-Black Tree (Java 8+) for O(log n)
 *    Step 7: size > capacity * 0.75 → RESIZE (double array, rehash everything)
 *
 * 3. Key numbers to remember:
 *    Default capacity: 16
 *    Load factor: 0.75
 *    Resize trigger: 16 × 0.75 = 12 entries
 *    Tree threshold: 8 nodes in one bucket
 *
 * 4. null key → always goes to bucket[0]
 *    HashMap is NOT thread-safe → use ConcurrentHashMap
 *
 * FOLLOW-UP:
 *   "What if hashCode always returns 1?" → all keys in bucket[0] → O(n) performance
 *   "HashMap vs LinkedHashMap vs TreeMap?" → see demo below
 * ============================================================
 */
public class Q05_HashMapInternal {

    public static void main(String[] args) {

        System.out.println("=== Basic HashMap operations ===");
        HashMap<String, Integer> map = new HashMap<>();

        map.put("Java",   1);
        map.put("Spring", 2);
        map.put("Java",   3);   // UPDATES — same key
        map.put(null,     0);   // null key → bucket[0]

        System.out.println("get('Java')  : " + map.get("Java"));   // 3 — updated
        System.out.println("get('Spring'): " + map.get("Spring")); // 2
        System.out.println("get(null)    : " + map.get(null));     // 0
        System.out.println("size         : " + map.size());        // 3 (not 4)

        System.out.println("\n=== Iteration order NOT guaranteed ===");
        map.forEach((k, v) -> System.out.println("  " + k + " → " + v));

        System.out.println("\n=== LinkedHashMap — preserves insertion order ===");
        LinkedHashMap<String, Integer> linked = new LinkedHashMap<>();
        linked.put("Banana", 2);
        linked.put("Apple",  1);
        linked.put("Cherry", 3);
        linked.forEach((k, v) -> System.out.print(k + " "));
        System.out.println();  // Banana Apple Cherry

        System.out.println("\n=== TreeMap — sorted by key ===");
        TreeMap<String, Integer> tree = new TreeMap<>(linked);
        tree.forEach((k, v) -> System.out.print(k + " "));
        System.out.println();  // Apple Banana Cherry

        System.out.println("\n=== Bad hashCode impact ===");
        // If many keys hash to same bucket → performance degrades
        // Java 8 converts bucket chain to Red-Black Tree when > 8 nodes
        // That's why good hashCode distribution matters

        System.out.println("\n=== Summary ===");
        System.out.println("hashCode()  → WHICH bucket");
        System.out.println("equals()    → WHICH entry inside the bucket");
        System.out.println("HashMap     → no order guaranteed");
        System.out.println("LinkedHashMap → insertion order");
        System.out.println("TreeMap     → sorted order (uses Red-Black Tree)");
        System.out.println("None are thread-safe → use ConcurrentHashMap");
    }
}
