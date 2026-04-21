package com.qburst;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaces {
    public static void main(String[] args) {
        // 1. Predicate - boolean logic : Takes input → returns boolean
        Predicate<Integer> isEven = x -> x % 2 == 0;

        System.out.println("10 Is Even No?: " + isEven.test(10));
        System.out.println("13 Is Even No?: " + isEven.test(23));

        // Real use case
        List<Integer> list = Arrays.asList(3,5,2,6,4,3,4,8);
        list.stream()
                .filter(x -> x % 2 == 0)
                .forEach(System.out::println);

        // 2. Consumer - takes input, no return: Used for operations (printing, saving, etc.)
        Consumer<String> print = msg -> System.out.println(msg);
        print.accept("Hello how are you?");
        // Real use case
        list.forEach(x -> System.out.println("Number: " + x));

        // 3. Supplier → no input, returns value
        Supplier<Double> random = () -> Math.random();
        System.out.println("Random Value: " + random.get());
        // Real Use Case: Lazy loading, Generating values

        // 4. Function → input → output

    }
}
