package com.dipdeveloper.accenture.q13;

import java.util.*;
import java.util.stream.Collectors;

/**
 * ============================================================
 * Q13 — Java 8 Streams — filter, map, reduce, collect
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. Stream = a pipeline of operations on a data source (collection, array, I/O)
 *    - Does NOT modify the original collection
 *    - Can be used only ONCE (consumed)
 *    - LAZY — intermediate ops don't run until terminal op is called
 *
 * 2. Two types of operations:
 *    Intermediate (lazy, return Stream) → filter, map, flatMap, sorted, distinct, limit, skip
 *    Terminal (triggers execution)      → collect, forEach, count, reduce, findFirst, anyMatch
 *
 * 3. Common operations:
 *    filter(predicate)  → keep elements matching condition
 *    map(function)      → transform each element
 *    sorted()           → sort (natural or with Comparator)
 *    distinct()         → remove duplicates
 *    collect()          → gather results into List, Map, Set
 *    reduce()           → combine all elements into one value
 *    count()            → number of elements
 *    findFirst()        → first element wrapped in Optional
 *
 * 4. LAZY evaluation example:
 *    filter().map() doesn't execute until collect()/forEach() is called
 *    → if you add a count limit (limit(5)), it STOPS early — efficient
 *
 * FOLLOW-UP:
 *   "Difference between map() and flatMap()?" → map=one-to-one, flatMap=one-to-many(flattens)
 *   "Is stream reusable?" → NO — throws IllegalStateException if reused
 * ============================================================
 */
public class Q13_StreamAPI {

    static class Employee {
        String name;
        String dept;
        double salary;

        Employee(String name, String dept, double salary) {
            this.name = name; this.dept = dept; this.salary = salary;
        }
        @Override public String toString() { return name + "(" + dept + "," + salary + ")"; }
    }

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "Engineering", 90_000),
                new Employee("Bob",   "Marketing",   65_000),
                new Employee("Carol", "Engineering", 95_000),
                new Employee("Dave",  "Marketing",   70_000),
                new Employee("Eve",   "Engineering", 80_000)
        );

        System.out.println("=== filter — only Engineering ===");
        employees.stream()
                 .filter(e -> e.dept.equals("Engineering"))
                 .forEach(System.out::println);

        System.out.println("\n=== map — extract names ===");
        List<String> names = employees.stream()
                .map(e -> e.name)
                .collect(Collectors.toList());
        System.out.println(names);

        System.out.println("\n=== filter + map + sorted ===");
        employees.stream()
                 .filter(e -> e.salary > 70_000)
                 .map(e -> e.name.toUpperCase())
                 .sorted()
                 .forEach(System.out::println);

        System.out.println("\n=== count ===");
        long engCount = employees.stream()
                .filter(e -> e.dept.equals("Engineering"))
                .count();
        System.out.println("Engineering count: " + engCount);

        System.out.println("\n=== reduce — sum salaries ===");
        double totalSalary = employees.stream()
                .mapToDouble(e -> e.salary)
                .sum();
        System.out.println("Total salary: " + totalSalary);

        System.out.println("\n=== collect — group by dept ===");
        Map<String, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(e -> e.dept));
        byDept.forEach((dept, emps) -> System.out.println(dept + ": " + emps));

        System.out.println("\n=== findFirst + Optional ===");
        Optional<Employee> first = employees.stream()
                .filter(e -> e.salary > 85_000)
                .findFirst();
        first.ifPresent(e -> System.out.println("First >85k: " + e.name));

        System.out.println("\n=== anyMatch / allMatch / noneMatch ===");
        System.out.println("Any > 90k? " + employees.stream().anyMatch(e -> e.salary > 90_000));
        System.out.println("All > 50k? " + employees.stream().allMatch(e -> e.salary > 50_000));

        System.out.println("\n=== Streams are LAZY — show with print ===");
        System.out.println("Building pipeline (nothing runs yet)...");
        var pipeline = employees.stream()
                .filter(e -> { System.out.println("  filter: " + e.name); return e.salary > 70_000; })
                .map(e -> { System.out.println("  map: " + e.name); return e.name; });
        System.out.println("Now calling terminal operation (findFirst):");
        pipeline.findFirst().ifPresent(n -> System.out.println("Found: " + n));
        // Note: stops after first match — lazy!
    }
}
