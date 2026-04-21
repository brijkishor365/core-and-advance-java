package com.qburst;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamApi {

    public static void main(String[] args) {

        List<Integer> nums = Arrays.asList(23, 2, 24, 434, 12, 53, 122, 24, 2);

        List<String> names = Arrays.asList("Brij", "Amit", "Ramesh", "Amit", "Suresh");

        List<Student> students = Arrays.asList(
                new Student(1, "Brij", 28),
                new Student(2, "Amit", 25),
                new Student(3, "Ramesh", 30),
                new Student(4, "Suresh", 22),
                new Student(5, "Amit", 27)
        );

        // --------------------------------------------------
        // 1. FILTER + MAP + SORT (BASIC)
        // --------------------------------------------------
        nums.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * 2)
                .sorted()
                .forEach(n -> System.out.println("Even * 2 sorted: " + n));

        // --------------------------------------------------
        // 2. DISTINCT (REMOVE DUPLICATES)
        // --------------------------------------------------
        nums.stream()
                .distinct()
                .forEach(n -> System.out.println("Distinct: " + n));

        // --------------------------------------------------
        // 3. LIMIT & SKIP (PAGINATION)
        // --------------------------------------------------
        nums.stream()
                .sorted()
                .skip(2)
                .limit(3)
                .forEach(n -> System.out.println("Pagination: " + n));

        // --------------------------------------------------
        // 4. COUNT
        // --------------------------------------------------
        long count = nums.stream().count();
        System.out.println("Count: " + count);

        // --------------------------------------------------
        // 5. MIN / MAX
        // --------------------------------------------------
        nums.stream().min(Integer::compareTo)
                .ifPresent(n -> System.out.println("Min: " + n));

        nums.stream().max(Integer::compareTo)
                .ifPresent(n -> System.out.println("Max: " + n));

        // --------------------------------------------------
        // 6. REDUCE (SUM, PRODUCT)
        // --------------------------------------------------
        int sum = nums.stream().reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);

        int product = nums.stream().reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);

        // --------------------------------------------------
        // 7. COLLECT (TO LIST / SET)
        // --------------------------------------------------
        List<Integer> evenList = nums.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());

        Set<Integer> uniqueSet = nums.stream()
                .collect(Collectors.toSet());

        System.out.println("Even List: " + evenList);
        System.out.println("Set: " + uniqueSet);

        // --------------------------------------------------
        // 8. GROUPING BY
        // --------------------------------------------------
        Map<String, List<Student>> groupedByName =
                students.stream()
                        .collect(Collectors.groupingBy(Student::getName));

        System.out.println("Grouped By Name: " + groupedByName);

        // --------------------------------------------------
        // 9. COUNT BY GROUP
        // --------------------------------------------------
        Map<String, Long> countByName =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getName,
                                Collectors.counting()
                        ));

        System.out.println("Count By Name: " + countByName);

        // --------------------------------------------------
        // 10. PARTITIONING (TRUE/FALSE)
        // --------------------------------------------------
        Map<Boolean, List<Integer>> partition =
                nums.stream()
                        .collect(Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println("Partition Even/Odd: " + partition);

        // --------------------------------------------------
        // 11. SORTING OBJECTS
        // --------------------------------------------------
        students.stream()
                .sorted(Comparator.comparing(Student::getAge))
                .forEach(s -> System.out.println("Sorted by Age: " + s));

        // --------------------------------------------------
        // 12. MULTI-LEVEL SORTING
        // --------------------------------------------------
        students.stream()
                .sorted(Comparator.comparing(Student::getName)
                        .thenComparing(Student::getAge))
                .forEach(s -> System.out.println("Multi Sort: " + s));

        // --------------------------------------------------
        // 13. MAP TO OBJECT
        // --------------------------------------------------
        List<String> studentNames = students.stream()
                .map(Student::getName)
                .collect(Collectors.toList());

        System.out.println("Names: " + studentNames);

        // --------------------------------------------------
        // 14. FLATMAP (IMPORTANT INTERVIEW)
        // --------------------------------------------------
        List<List<String>> listOfLists = Arrays.asList(
                Arrays.asList("A", "B"),
                Arrays.asList("C", "D")
        );

        listOfLists.stream()
                .flatMap(Collection::stream)
                .forEach(s -> System.out.println("FlatMap: " + s));

        // --------------------------------------------------
        // 15. FIND FIRST / ANY
        // --------------------------------------------------
        nums.stream()
                .findFirst()
                .ifPresent(n -> System.out.println("First: " + n));

        nums.stream()
                .findAny()
                .ifPresent(n -> System.out.println("Any: " + n));

        // --------------------------------------------------
        // 16. MATCH OPERATIONS
        // --------------------------------------------------
        boolean allMatch = nums.stream().allMatch(n -> n > 0);
        boolean anyMatch = nums.stream().anyMatch(n -> n > 100);
        boolean noneMatch = nums.stream().noneMatch(n -> n < 0);

        System.out.println("All > 0: " + allMatch);
        System.out.println("Any > 100: " + anyMatch);
        System.out.println("None < 0: " + noneMatch);

        // --------------------------------------------------
        // 17. TO MAP
        // --------------------------------------------------
        Map<Integer, String> studentMap =
                students.stream()
                        .collect(Collectors.toMap(
                                Student::getId,
                                Student::getName
                        ));

        System.out.println("Student Map: " + studentMap);

        // --------------------------------------------------
        // 18. DUPLICATE ELEMENTS
        // --------------------------------------------------
        Set<Integer> duplicates = nums.stream()
                .filter(n -> Collections.frequency(nums, n) > 1)
                .collect(Collectors.toSet());

        System.out.println("Duplicates: " + duplicates);

        // --------------------------------------------------
        // 19. FREQUENCY MAP
        // --------------------------------------------------
        Map<Integer, Long> freqMap =
                nums.stream()
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        ));

        System.out.println("Frequency Map: " + freqMap);

        // --------------------------------------------------
        // 20. PARALLEL STREAM
        // --------------------------------------------------
        nums.parallelStream()
                .forEach(n -> System.out.println("Parallel: " + n));

        // --------------------------------------------------
        // 21. OPTIONAL HANDLING
        // --------------------------------------------------
        Optional<Integer> first = nums.stream().findFirst();

        Integer value = first.orElse(0);
        System.out.println("Optional Value: " + value);

        // --------------------------------------------------
        // 22. STRING OPERATIONS
        // --------------------------------------------------
        names.stream()
                .filter(name -> name.startsWith("A"))
                .map(String::toUpperCase)
                .forEach(n -> System.out.println("Names with A: " + n));
    }

    // --------------------------------------------------
    // MODEL CLASS
    // --------------------------------------------------
    static class Student {
        private int id;
        private String name;
        private int age;

        public Student(int id, String name, int age) {
            this.id = id;
            this.name = name;
            this.age = age;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public int getAge() { return age; }

        @Override
        public String toString() {
            return id + " " + name + " " + age;
        }
    }
}