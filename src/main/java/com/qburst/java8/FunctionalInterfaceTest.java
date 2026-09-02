package com.qburst.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionalInterfaceTest {
    public static void main(String[] args) {

        FunctionalInterfaceWithDefaultAndStatic fn = (n1, n2) -> n1 - n2;

        System.out.println("Adding Number : " + fn.AddNumber(10, 40));
        System.out.println(fn.sampleAddition());
        FunctionalInterfaceWithDefaultAndStatic.printSample();

        // Predicate
        // check number is even or not
        Predicate<Integer> isEven = n -> n % 2 == 0;
        System.out.println("Is Number Even? " + isEven.test(12));

        // print all even no from list
        List<Integer> list = Arrays.asList(2, 6, 7, 21, 8, 9, 10, 9, 3);
        List<Integer> eveList = list
                .stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 4)
                .toList();
        System.out.println("All Even No and multiply from List and sort in desc: " + eveList);

        List<Integer> primeNumbers = list
                .stream()
                .filter(n -> {
                    if (n <= 1) return false;
                    for (int i = 2; i <= Math.sqrt(n); i++) {
                        if (n % i == 0) return false;
                    }
                    return true;
                })
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println("All Price Numbers from list: " + primeNumbers);
        primeNumbers.forEach(x -> System.out.println("Prime Number is: " + x));


        // multiply each element of an array and print on console
        list.stream()
                .map(x -> x * 2)
                .forEach(System.out::println);

        Optional<Integer> reduce = list
                .stream()
                .reduce((x, y) -> x + y);
        reduce.ifPresent(System.out::println);
//        System.out.println("Reduce: " + reduce);

        // Function
        Function<String, Integer> length = str -> str.length();
        System.out.println("Function: " + length.apply("Brij"));
    }
}
