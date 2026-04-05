package com.dipdeveloper.accenture.q06;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * ============================================================
 * Q06 — Comparable vs Comparator
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. Comparable — "I know how to compare MYSELF"
 *    - Implemented inside the class (implements Comparable<T>)
 *    - Method: compareTo(T other)
 *    - Defines NATURAL / DEFAULT ordering
 *    - Used by: Collections.sort(list), Arrays.sort(), TreeSet, TreeMap
 *
 * 2. Comparator — "I define how to compare TWO objects EXTERNALLY"
 *    - Separate class or lambda (NOT inside the entity class)
 *    - Method: compare(T o1, T o2)
 *    - Can define MULTIPLE orderings for the same class
 *    - Java 8: Comparator.comparing() factory method
 *
 * 3. Return values (same rule for both):
 *    negative → first is LESS THAN second
 *    zero     → EQUAL
 *    positive → first is GREATER THAN second
 *
 * 4. When to use which:
 *    Comparable → natural order, e.g. Employee sorted by ID by default
 *    Comparator → custom/multiple sorts, e.g. by name, salary, dept — pick at call site
 *
 * FOLLOW-UP:
 *   "Can a class implement both?" → Yes
 *   "What does Comparator.comparing() return?" → A Comparator<T>
 * ============================================================
 */
public class Q06_ComparableVsComparator {

    // Comparable — natural order = by salary
    static class Employee implements Comparable<Employee> {
        String name;
        String dept;
        int salary;

        Employee(String name, String dept, int salary) {
            this.name = name; this.dept = dept; this.salary = salary;
        }

        @Override
        public int compareTo(Employee other) {
            return Integer.compare(this.salary, other.salary); // natural = ascending salary
        }

        @Override
        public String toString() {
            return name + "(" + salary + ")";
        }
    }

    public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee("Zara",  "Eng",       90_000));
        employees.add(new Employee("Alice", "Marketing", 65_000));
        employees.add(new Employee("Bob",   "Eng",       75_000));
        employees.add(new Employee("Carol", "Marketing", 95_000));

        System.out.println("=== Comparable — natural order (by salary) ===");
        Collections.sort(employees);   // uses compareTo()
        System.out.println(employees);

        System.out.println("\n=== Comparator — by name (external, Java 8 lambda) ===");
        employees.sort(Comparator.comparing(e -> e.name));
        System.out.println(employees);

        System.out.println("\n=== Comparator — highest salary first ===");
        employees.sort(Comparator.comparingInt((Employee e) -> e.salary).reversed());
        System.out.println(employees);

        System.out.println("\n=== Comparator — by dept, then salary ===");
        employees.sort(Comparator.comparing((Employee e) -> e.dept)
                                 .thenComparingInt(e -> e.salary));
        employees.forEach(e -> System.out.println("  " + e.dept + " | " + e));

        System.out.println("\n=== Key Difference ===");
        System.out.println("Comparable  → inside class  → one natural order  → compareTo()");
        System.out.println("Comparator  → outside class → many custom orders → compare()");
        System.out.println("Both return: negative(less), 0(equal), positive(greater)");
    }
}
