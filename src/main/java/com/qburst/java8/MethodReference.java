package com.qburst.java8;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class MethodReference {
    public static void main(String[] args) {
        String prefix = "Hello ";
        // use instance method
        Function<String, String> greeter = name -> prefix.concat(name);
        System.out.println(greeter.apply("Brij! How are you?"));

        Function<String, String> greeter1 = prefix::concat;

        System.out.println(greeter1.apply("Amit! How are you?"));

        System.out.println("==============================================");

        List<String> studentNames = Arrays.asList("Brij", "Amit Kumar", "Satish Gupta", "Mohmd Husain", "Brajendra Kumar", "Saman Kumar", "Brij", "Sahil", "Amit Kumar");
        List<Integer> nums = Arrays.asList(43, 24, 12, 5, 67, 12, 44, 66, 88, 22, 45, 66, 89, 11, 22, 43, 75, 12, 33, 44, 23, 29);

        String uppercaseStudentNames = studentNames
                .stream()
                .filter(str -> str.startsWith("S"))
                .map(str -> str.substring(0, 1).toLowerCase() + str.toUpperCase().substring(1, str.length()))
                .collect(Collectors.joining(", "));

        System.out.println(uppercaseStudentNames);
        System.out.println("==============================================");

        studentNames
                .stream()
                .distinct()
                .forEach(System.out::println);

        System.out.println("==============================================");
        List<String> removeFnL = studentNames
                .stream()
                .skip(1)
                .limit(5)
                .toList();

        System.out.println("Removed first and print with limit: " + removeFnL);

        // find min and max values from array
        nums.stream()
                .min(Integer::compareTo)
                .ifPresent(System.out::println);

        nums.stream()
                .max(Integer::compareTo)
                .ifPresent(System.out::println);

        Map<Integer, Long> duplicateNums = nums.stream()
                .collect(Collectors.groupingBy(
                        n ->n,
                        Collectors.counting()
                ));

        System.out.println(duplicateNums);

        Set<String> set1 = new HashSet<>();

        Set<String> duplicateSet = studentNames
                .stream()
                .filter(str -> !set1.add(str))
                .collect(Collectors.toSet());

        System.out.println("Duplicate Sets: ");
        System.out.println(duplicateSet);

        Map<Integer, Long> findOnlyDuplicates = nums.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(n -> n.getValue() > 1)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue
                ));

        System.out.println("Duplicate Numbers: " + findOnlyDuplicates);
    }
}
