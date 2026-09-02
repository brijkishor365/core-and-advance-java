package com.qburst.java8;

import java.time.*;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamApiLearning {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(23, 56, 12, 34, 65, 45, 23, 45, 56, 45, 67, 87, 97, 76, 12);

        // get list prime numbers
        List<Integer> primeListResult = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n + 2)
                .toList();
        System.out.println("Prime numbers with +2: " + primeListResult);

        List<Integer> removeDuplicate = numbers.stream().distinct().toList();
        System.out.println("Removed Duplicates: " + removeDuplicate);

        System.out.println("Remove duplicates using collectors: " + numbers.stream().collect(Collectors.toSet()));

        System.out.println("Total Elements: " + (long) numbers.size());
        System.out.println("Sorted List in DESC with limit: " + numbers.stream().sorted(Comparator.reverseOrder()).limit(10).toList());

        System.out.println("Find First Element: " + numbers.stream().filter(n -> n > 80).findFirst());
        System.out.println("Find First AnyMatch Element: " + numbers.stream().anyMatch(n -> n > 80));
        System.out.println("Find AllMatch Element: " + numbers.stream().allMatch(n -> n > 4));

        //Reduce
        System.out.println("Sum: " + numbers.stream().reduce(1, (x, y) -> x * y));

        System.out.println("Minimum: " + numbers.stream().reduce(Integer.MAX_VALUE, Integer::min));
        System.out.println("Maximum: " + numbers.stream().reduce(Integer::max));

        // combine values
        System.out.println("Concatenate: " + numbers.stream().reduce(0, Integer::sum));

        // flatmap
        List<String> courses = Arrays.asList("BCA", "MCA", "BBA", "BSc", "MSc", "PhD", "BA", "MA");
        List<List<String>> students = List.of(
                List.of("Aman", "Suman"),
                List.of("Rohit", "Saya", "Vikas")
        );
        List<String> flattenStudents = students.stream()
                .flatMap(studentList -> studentList.stream())
                .toList();
        System.out.println(flattenStudents);

        System.out.println(students.stream().map(list -> list).toList());

        // Orders → Items
//        List<Item> items =
//                customers.stream()
//                        .flatMap(customer -> customer.getOrders().stream())
//                        .flatMap(order -> order.getItems().stream())
//                        .toList();

        // avoid null
//        .flatMap(customer ->
//                customer.getOrders() == null
//                        ? Stream.empty()
//                        : customer.getOrders().stream()
//        )


        // split string to words

        List<String> sentences = List.of("Hello! How are you?", "What are you doing here?");

        List<String> words = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .toList();
        System.out.println(words);

        String sentence2 = "This is QBurst Noida office";
        List<String> sentence2List = Arrays.stream(sentence2.split(" ")).toList();

        System.out.println(sentence2List);

        System.out.println("Local Date now: " + LocalDate.now());
        System.out.println("Local Datetime now: " + LocalDateTime.now());
        System.out.println("Local Time now: " + LocalTime.now());
        System.out.println("Local Datetime now: " + LocalDateTime.now());
        System.out.println("Datetime with Zone: " + ZonedDateTime.now(ZoneId.of("Asia/Kolkata")));
        System.out.println("Instant UTC timeline: " + Instant.now());

        Map<String, Integer> ages = new HashMap<>();
        ages.put("Amit", 34);
        ages.put("Vikas", 32);

        System.out.println("Ages: " + ages);

        // collectors

        List<String> nameList =  List.of("Amit", "Ankit", "Rahul", "Ravi", "Brij");

        System.out.println("Collectors.joining() example with prefix and suffix: " + nameList.stream().collect(Collectors.joining(", ", "[", "]")));
        System.out.println("Collectors.joining() example: " + nameList.stream().collect(Collectors.joining()));
        System.out.println("Collectors.joining() example and print in DESC: " + nameList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.joining(", ")));
        System.out.println("Collectors.counting() example " + nameList.stream().collect(Collectors.counting()));

        Map<Integer, Long> duplicateNumbers = numbers.stream()
                .collect(
                        Collectors.groupingBy(
                                // Function.identity(),
                                n -> n,
                                Collectors.counting()
                        )
                )
                .entrySet()
                .stream()
                .filter(n -> n.getValue() > 1)
                .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue
                        )
                );

        System.out.println("Duplicate Numbers: " + duplicateNumbers);

        Map<Character, List<String>> nameGroups = nameList.stream().collect(Collectors.groupingBy(name -> name.charAt(0)));
        System.out.println("Group name by matching char: " + nameGroups);


        // get only duplicate numbers
        List<Integer> onlyDuplicateNumbers = numbers.stream()
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                        )
                )
                .entrySet()
                .stream()
                .filter(n -> n.getValue() > 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println("Print Only Duplicate Values: " + onlyDuplicateNumbers);

    }
}
