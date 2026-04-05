package com.dipdeveloper.accenture.q02;

import java.util.HashMap;
import java.util.Objects;

/**
 * ============================================================
 * Q02 — == vs .equals() and the hashCode() contract
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. == compares REFERENCES (memory address)
 *    .equals() compares CONTENT (value)
 *
 * 2. For String: .equals() is overridden → compares characters
 *    For custom class: .equals() defaults to == unless YOU override it
 *
 * 3. hashCode() contract — THE most important rule:
 *    If a.equals(b) is TRUE → a.hashCode() MUST equal b.hashCode()
 *    Reverse is NOT required: same hashCode doesn't mean equals()
 *
 * 4. Why does this matter?
 *    HashMap uses hashCode to find the bucket, then equals() to find the exact entry
 *    If you override equals() but NOT hashCode → HashMap breaks silently!
 *    Demo below shows this exact bug.
 *
 * FOLLOW-UP they may ask:
 *   "What is a hash collision?" → Two different keys get same hashCode → same bucket
 *   "Can two objects have same hashCode but not be equal?" → YES (collision)
 * ============================================================
 */
public class Q02_EqualsHashCode {

    // Employee WITHOUT proper equals/hashCode
    static class EmployeeBad {
        String name;
        int id;
        EmployeeBad(String name, int id) { this.name = name; this.id = id; }
    }

    // Employee WITH proper equals + hashCode
    static class EmployeeGood {
        String name;
        int id;
        EmployeeGood(String name, int id) { this.name = name; this.id = id; }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof EmployeeGood)) return false;
            EmployeeGood e = (EmployeeGood) o;
            return id == e.id && Objects.equals(name, e.name);
        }

        @Override
        public int hashCode() {
            return Objects.hash(name, id);
        }
    }

    public static void main(String[] args) {

        System.out.println("=== == vs .equals() ===");
        String s1 = new String("Accenture");
        String s2 = new String("Accenture");
        System.out.println("s1 == s2        : " + (s1 == s2));       // false — diff objects
        System.out.println("s1.equals(s2)   : " + s1.equals(s2));    // true  — same content

        System.out.println("\n=== Custom class WITHOUT equals/hashCode (BROKEN) ===");
        EmployeeBad e1 = new EmployeeBad("Dip", 101);
        EmployeeBad e2 = new EmployeeBad("Dip", 101);
        System.out.println("e1.equals(e2) : " + e1.equals(e2));  // false — same data, but == behavior!

        HashMap<EmployeeBad, String> mapBad = new HashMap<>();
        mapBad.put(e1, "Engineer");
        System.out.println("mapBad.get(e2): " + mapBad.get(e2)); // null! HashMap can't find it

        System.out.println("\n=== Custom class WITH equals + hashCode (CORRECT) ===");
        EmployeeGood g1 = new EmployeeGood("Dip", 101);
        EmployeeGood g2 = new EmployeeGood("Dip", 101);
        System.out.println("g1.equals(g2) : " + g1.equals(g2));  // true

        HashMap<EmployeeGood, String> mapGood = new HashMap<>();
        mapGood.put(g1, "Engineer");
        System.out.println("mapGood.get(g2): " + mapGood.get(g2)); // Engineer ✅

        System.out.println("\n=== hashCode contract ===");
        System.out.println("g1.hashCode() : " + g1.hashCode());
        System.out.println("g2.hashCode() : " + g2.hashCode());
        System.out.println("Same hashCode? : " + (g1.hashCode() == g2.hashCode())); // true

        System.out.println("\nRule: equals=true → hashCode MUST be same");
        System.out.println("      same hashCode → equals may be false (collision is ok)");
    }
}
