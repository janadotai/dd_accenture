package com.dipdeveloper.accenture.q14;

import java.util.Optional;

/**
 * ============================================================
 * Q14 — Java 8 Optional — avoid NullPointerException
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. Optional<T> = a container that may or may not hold a non-null value
 *    Introduced in Java 8 to express "this might be absent" explicitly
 *    Instead of returning null → return Optional.empty()
 *
 * 2. Why Optional?
 *    NullPointerException is the most common Java bug
 *    Optional forces the caller to handle the "absent" case
 *    Makes code more readable — the API signals "this might not exist"
 *
 * 3. Creating Optional:
 *    Optional.of(value)          → value MUST not be null (NPE if null)
 *    Optional.ofNullable(value)  → value CAN be null → returns empty Optional
 *    Optional.empty()            → explicitly empty
 *
 * 4. Key methods:
 *    isPresent()    → true if value exists
 *    get()          → get value (throws if empty — use carefully)
 *    orElse(x)      → return value OR default x
 *    orElseGet(λ)   → return value OR call lambda (lazy — only if empty)
 *    orElseThrow(λ) → return value OR throw exception
 *    ifPresent(λ)   → execute lambda only if value present
 *    map(λ)         → transform value if present, else empty
 *    filter(pred)   → keep if present AND matches predicate
 *
 * 5. Anti-patterns (show what NOT to do):
 *    - Wrapping optional in optional
 *    - Using Optional as method parameter
 *    - Using get() without isPresent() check
 *
 * FOLLOW-UP:
 *   "orElse vs orElseGet?" → orElse always evaluates default, orElseGet only when empty
 * ============================================================
 */
public class Q14_Optional {

    static class User {
        String name;
        String email;
        User(String name, String email) { this.name = name; this.email = email; }
    }

    // Returns Optional — signals "user might not exist"
    static Optional<User> findUserById(int id) {
        if (id == 1) return Optional.of(new User("Dip", "dip@example.com"));
        if (id == 2) return Optional.of(new User("Alice", null));  // email might be null
        return Optional.empty();  // user not found
    }

    public static void main(String[] args) {

        System.out.println("=== Creating Optional ===");
        Optional<String> present  = Optional.of("Hello");
        Optional<String> empty    = Optional.empty();
        Optional<String> nullable = Optional.ofNullable(null);  // safe null wrapping

        System.out.println("present.isPresent()  : " + present.isPresent());
        System.out.println("empty.isPresent()    : " + empty.isPresent());
        System.out.println("nullable.isPresent() : " + nullable.isPresent());

        System.out.println("\n=== orElse vs orElseGet ===");
        System.out.println("orElse   : " + empty.orElse("Default Value"));
        System.out.println("orElseGet: " + empty.orElseGet(() -> "Lazy Default"));
        // orElse always evaluates the default; orElseGet only when empty (lazy)

        System.out.println("\n=== ifPresent ===");
        present.ifPresent(v -> System.out.println("ifPresent value: " + v));
        empty.ifPresent(v -> System.out.println("This won't print"));

        System.out.println("\n=== map — transform if present ===");
        Optional<Integer> length = present.map(String::length);
        System.out.println("length: " + length.orElse(0));

        System.out.println("\n=== orElseThrow (Spring Boot pattern) ===");
        try {
            User user = findUserById(99)
                    .orElseThrow(() -> new RuntimeException("User not found!"));
        } catch (RuntimeException e) {
            System.out.println("orElseThrow caught: " + e.getMessage());
        }

        System.out.println("\n=== Real findUserById usage ===");
        findUserById(1).ifPresent(u ->
                System.out.println("Found: " + u.name + " (" + u.email + ")"));

        findUserById(2).map(u -> Optional.ofNullable(u.email).orElse("no-email@default.com"))
                       .ifPresent(email -> System.out.println("Email: " + email));

        System.out.println("\n=== Anti-pattern: DON'T do this ===");
        System.out.println("BAD: optional.get() without isPresent() → NoSuchElementException");
        System.out.println("BAD: Optional as method parameter → use overloading instead");
        System.out.println("BAD: Optional<Optional<T>>           → just wrong");

        System.out.println("\n=== Summary ===");
        System.out.println("Optional → express 'might be absent', force handling of null case");
        System.out.println("orElse(x)       → always evaluates x");
        System.out.println("orElseGet(λ)    → lazy — only evaluates if empty");
        System.out.println("orElseThrow(λ)  → Spring Boot pattern for service methods");
    }
}
