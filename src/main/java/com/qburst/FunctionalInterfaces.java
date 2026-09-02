package com.qburst;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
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
        list.stream()
                .map(x -> x * x)
                .forEach(System.out::println);

        // 5. BinaryOperator → same type input/output
        list.stream()
                .reduce(Integer::sum);


        // 4. “ByPredicate”, “ByConsumer”, “ByFunction”
        List<Integer> nums = Arrays.asList(1,2,3,4,5,6);

        List<Integer> even = filterByPredicate(nums, x -> x % 2 == 0);

        System.out.println("filterByPredicate-> check even no: " + even);

        processByConsumer(nums, x -> System.out.println(x));

        List<Integer> squares = transformByFunction(nums, x -> x * x);

    }


    public static List<Integer> filterByPredicate(List<Integer> list, Predicate<Integer> predicate) {
        List<Integer> result = new ArrayList<>();
        for (Integer num : list) {
            if (predicate.test(num)) {
                result.add(num);
            }
        }
        return result;
    }

    public static void processByConsumer(List<Integer> list, Consumer<Integer> consumer) {
        for (Integer num : list) {
            consumer.accept(num);
        }
    }

    public static List<Integer> transformByFunction(List<Integer> list, Function<Integer, Integer> function) {
        List<Integer> result = new ArrayList<>();
        for (Integer num : list) {
            result.add(function.apply(num));
        }
        return result;
    }
}
