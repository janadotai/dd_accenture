package com.dipdeveloper.accenture.q15;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

/**
 * ============================================================
 * Q15 — Java 8 Lambda + Functional Interface
 * ============================================================
 *
 * SPEAKING POINTS:
 *
 * 1. Lambda = concise way to implement a Functional Interface
 *    Syntax: (params) -> expression  or  (params) -> { statements; }
 *    Replaces anonymous inner class — less boilerplate
 *
 * 2. Functional Interface = interface with EXACTLY ONE abstract method
 *    Annotated with @FunctionalInterface (optional but recommended)
 *    Java 8 built-in ones (java.util.function package):
 *
 *    Function<T, R>   → apply(T t)         → T to R     (transform)
 *    Consumer<T>      → accept(T t)        → T to void  (consume/process)
 *    Supplier<T>      → get()              → nothing to T (produce)
 *    Predicate<T>     → test(T t)          → T to boolean (test condition)
 *    BiFunction<T,U,R>→ apply(T t, U u)    → T+U to R
 *    UnaryOperator<T> → apply(T t)         → T to T
 *
 * 3. Method Reference = shorthand for lambda that just calls a method
 *    ClassName::staticMethod   → Integer::parseInt
 *    object::instanceMethod    → System.out::println
 *    ClassName::instanceMethod → String::toUpperCase
 *    ClassName::new            → constructor reference
 *
 * 4. Lambda captures effectively final variables from outer scope
 *
 * FOLLOW-UP:
 *   "Is Runnable a functional interface?" → Yes! run() is its one abstract method
 *   "Can you have default methods in functional interface?" → Yes
 * ============================================================
 */
public class Q15_LambdaFunctional {

    // Custom functional interface
    @FunctionalInterface
    interface MathOperation {
        double operate(double a, double b);
        // can have default method — still functional interface
        default String describe() { return "A math operation"; }
    }

    @FunctionalInterface
    interface Validator<T> {
        boolean validate(T value);
    }

    public static void main(String[] args) {

        System.out.println("=== Lambda vs Anonymous Class ===");
        // OLD way — anonymous inner class
        Runnable oldWay = new Runnable() {
            @Override public void run() { System.out.println("Old: anonymous class"); }
        };

        // NEW way — lambda (Runnable has one method: run())
        Runnable newWay = () -> System.out.println("New: lambda");

        oldWay.run();
        newWay.run();

        System.out.println("\n=== Custom @FunctionalInterface ===");
        MathOperation add = (a, b) -> a + b;
        MathOperation mul = (a, b) -> a * b;
        MathOperation div = (a, b) -> a / b;
        System.out.println("add(10, 3) = " + add.operate(10, 3));
        System.out.println("mul(10, 3) = " + mul.operate(10, 3));
        System.out.println("div(10, 3) = " + div.operate(10, 3));

        System.out.println("\n=== Built-in: Function<T, R> ===");
        Function<String, Integer> strLen = s -> s.length();
        Function<String, String>  toUpper = String::toUpperCase; // method ref
        System.out.println("length('Accenture') = " + strLen.apply("Accenture"));
        System.out.println("upper('hello')       = " + toUpper.apply("hello"));
        // chaining with andThen
        Function<String, String> trimAndUpper = ((Function<String,String>) String::trim).andThen(String::toUpperCase);
        System.out.println("trimAndUpper('  hi  ') = " + trimAndUpper.apply("  hi  "));

        System.out.println("\n=== Built-in: Predicate<T> ===");
        Predicate<Integer> isEven     = n -> n % 2 == 0;
        Predicate<Integer> isPositive = n -> n > 0;
        System.out.println("isEven(4)           = " + isEven.test(4));
        System.out.println("isEven AND positive(-4) = " + isEven.and(isPositive).test(-4));
        System.out.println("isEven OR positive(3)   = " + isEven.or(isPositive).test(3));

        System.out.println("\n=== Built-in: Consumer<T> + Supplier<T> ===");
        Consumer<String> print  = msg -> System.out.println("LOG: " + msg);
        Supplier<String> greet  = () -> "Welcome to Accenture!";
        print.accept("Processing...");
        System.out.println(greet.get());

        System.out.println("\n=== Custom Validator using Predicate ===");
        Validator<String> emailValid = s -> s != null && s.contains("@") && s.contains(".");
        System.out.println("'dip@test.com' valid?  " + emailValid.validate("dip@test.com"));
        System.out.println("'notanemail' valid?    " + emailValid.validate("notanemail"));

        System.out.println("\n=== Lambda in Streams (putting it together) ===");
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Dave", "Anna");
        names.stream()
             .filter(n -> n.startsWith("A"))    // lambda as Predicate
             .map(String::toUpperCase)           // method reference as Function
             .sorted()
             .forEach(System.out::println);      // method reference as Consumer

        System.out.println("\n=== Summary ===");
        System.out.println("Lambda   → concise anonymous function implementation");
        System.out.println("FI       → exactly one abstract method + @FunctionalInterface");
        System.out.println("Function → transform | Consumer → consume | Supplier → produce");
        System.out.println("Predicate → test/filter | Method ref → shorthand for lambda");
    }
}
