package com.dipdeveloper.accenture.q04;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * ============================================================
 * Q04 — ArrayList vs LinkedList — when to use which?
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. ArrayList = backed by a dynamic ARRAY
 *    - get(index) → O(1) — direct memory jump ✅
 *    - add at end → O(1) amortized (resizes by 50% when full)
 *    - add/remove in middle → O(n) — shifts all elements after it
 *
 * 2. LinkedList = doubly LINKED LIST (each node has prev + next pointer)
 *    - get(index) → O(n) — must traverse from head ❌
 *    - add/remove at HEAD or TAIL → O(1) — just pointer update ✅
 *    - add/remove in middle → O(1) to relink, but O(n) to find the position
 *
 * 3. Both MAINTAIN INSERTION ORDER — common interview trap!
 *
 * 4. When to use which:
 *    ArrayList → frequent READ by index, most everyday use cases
 *    LinkedList → frequent insert/delete at front or back (queue/deque use cases)
 *
 * 5. Memory: LinkedList uses MORE memory (2 extra pointers per node)
 *
 * FOLLOW-UP:
 *   "Which is faster for iteration?" → ArrayList (better CPU cache locality)
 *   "LinkedList implements which interfaces?" → List AND Deque
 * ============================================================
 */
public class Q04_ArrayListVsLinkedList {

    static final int SIZE = 100_000;

    public static void main(String[] args) {

        System.out.println("=== Both maintain insertion order ===");
        List<String> al = new ArrayList<>();
        List<String> ll = new LinkedList<>();
        for (String s : new String[]{"Java", "Spring", "Accenture", "Interview"}) {
            al.add(s);
            ll.add(s);
        }
        System.out.println("ArrayList  : " + al);
        System.out.println("LinkedList : " + ll);

        System.out.println("\n=== get(index) — ArrayList wins O(1) vs O(n) ===");
        ArrayList<Integer> bigAL = new ArrayList<>();
        LinkedList<Integer> bigLL = new LinkedList<>();
        for (int i = 0; i < SIZE; i++) { bigAL.add(i); bigLL.add(i); }

        long t = System.nanoTime();
        bigAL.get(SIZE - 1);   // direct array index — O(1)
        System.out.printf("ArrayList  get(last): %,dns  O(1)%n", System.nanoTime() - t);

        t = System.nanoTime();
        bigLL.get(SIZE - 1);   // must traverse from head — O(n)
        System.out.printf("LinkedList get(last): %,dns  O(n)%n", System.nanoTime() - t);

        System.out.println("\n=== add at beginning — LinkedList wins O(1) vs O(n) ===");
        t = System.nanoTime();
        bigAL.add(0, -1);      // shifts 100k elements — O(n)
        System.out.printf("ArrayList  add(0,-1): %,dns  O(n)%n", System.nanoTime() - t);

        t = System.nanoTime();
        ((LinkedList<Integer>) bigLL).addFirst(-1);  // pointer update only — O(1)
        System.out.printf("LinkedList addFirst : %,dns  O(1)%n", System.nanoTime() - t);

        System.out.println("\n=== LinkedList as Deque (queue + stack) ===");
        LinkedList<String> deque = new LinkedList<>();
        deque.addFirst("First");
        deque.addLast("Last");
        deque.addFirst("VeryFirst");
        System.out.println("As deque: " + deque);
        System.out.println("pollFirst: " + deque.pollFirst()); // VeryFirst removed

        System.out.println("\n=== When to use ===");
        System.out.println("ArrayList  → frequent get by index, most cases (default choice)");
        System.out.println("LinkedList → frequent add/remove at head/tail, queue behavior");
    }
}
