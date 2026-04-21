package com.qburst.collection;

import java.util.*;

public class MapInterfaceCollection {

    public static void main(String[] args) {

        // Initial Map
        Map<String, Integer> courseStudents = new HashMap<>();

        // ================= BASIC OPERATIONS =================
        courseStudents.put("bca", 2323);
        courseStudents.put("mca", 232);
        courseStudents.put("bba", 532);
        courseStudents.put("ba", 23234);
        courseStudents.put("ma", 2323);
        courseStudents.put("btech", 1232);
        courseStudents.put("mtech", 1232);

        System.out.println("Initial Map: " + courseStudents);

        // get()
        System.out.println("BA students: " + courseStudents.get("ba"));

        // containsKey & containsValue
        System.out.println("Has 'mba'? " + courseStudents.containsKey("mba"));
        System.out.println("Has value 232? " + courseStudents.containsValue(232));

        // remove()
        courseStudents.remove("mca");
        System.out.println("After removing mca: " + courseStudents);

        // ================= SAFE OPERATIONS =================

        // getOrDefault()
        int mbaStudents = courseStudents.getOrDefault("mba", 0);
        System.out.println("MBA students (default): " + mbaStudents);

        // putIfAbsent()
        courseStudents.putIfAbsent("mba", 100);
        System.out.println("After putIfAbsent mba: " + courseStudents);

        // ================= UPDATE OPERATIONS =================

        // replace()
        courseStudents.replace("ba", 9000);

        // replace with condition
        courseStudents.replace("bca", 2323, 3000);

        System.out.println("After replace: " + courseStudents);

        // ================= COMPUTE METHODS =================

        // compute()
        courseStudents.compute("btech", (key, val) -> val + 500);

        // computeIfAbsent()
        courseStudents.computeIfAbsent("phd", k -> 50);

        // computeIfPresent()
        courseStudents.computeIfPresent("ma", (k, v) -> v + 100);

        System.out.println("After compute operations: " + courseStudents);

        // ================= MERGE (VERY IMPORTANT) =================

        // real use case: increment count
        courseStudents.merge("bca", 100, Integer::sum);

        System.out.println("After merge (bca +100): " + courseStudents);

        // ================= ITERATION METHODS =================

        System.out.println("\n--- EntrySet Iteration ---");
        for (Map.Entry<String, Integer> entry : courseStudents.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }

        System.out.println("\n--- KeySet Iteration ---");
        for (String key : courseStudents.keySet()) {
            System.out.println(key + " => " + courseStudents.get(key));
        }

        System.out.println("\n--- forEach (Lambda) ---");
        courseStudents.forEach((k, v) ->
                System.out.println("Course: " + k + ", Students: " + v)
        );

        // ================= SORTING =================

        System.out.println("\n--- Sorted by Key ---");
        Map<String, Integer> sortedMap = new TreeMap<>(courseStudents);
        System.out.println(sortedMap);

        System.out.println("\n--- Sorted by Value ---");
        courseStudents.entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue())
                .forEach(System.out::println);

        // ================= REAL USE CASE =================

        // 1. Count frequency of elements
        List<String> courses = Arrays.asList("java", "php", "java", "node", "php", "java");

        Map<String, Integer> frequencyMap = new HashMap<>();

        for (String course : courses) {
            frequencyMap.merge(course, 1, Integer::sum);
        }

        System.out.println("\nCourse Frequency: " + frequencyMap);

        // 2. Caching example
        Map<Integer, String> userCache = new HashMap<>();
        userCache.put(1, "Brij");
        userCache.put(2, "Amit");

        System.out.println("User from cache: " + userCache.get(1));

        // ================= CLEANUP =================

        System.out.println("Size: " + courseStudents.size());
        System.out.println("Is Empty: " + courseStudents.isEmpty());

        courseStudents.clear();
        System.out.println("After clear: " + courseStudents);
    }
}