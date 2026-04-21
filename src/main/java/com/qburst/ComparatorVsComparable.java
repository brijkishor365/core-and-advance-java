package com.qburst;

import java.util.*;

class StudentData implements Comparable<StudentData> {
    int age;
    String name;

    public StudentData(int age, String name) {
        this.age = age;
        this.name = name;
    }

    @Override
    public int compareTo(StudentData s) {
        return this.age - s.age; // sort by age
    }

    @Override
    public String toString() {
        return age + " - " + name;
    }
}

public class ComparatorVsComparable {
    public static void main(String[] args) {

        // Lambda Comparator (based on last digit)
        Comparator<Integer> comparator = (i, j) -> Integer.compare(i % 10, j % 10);

        List<Integer> nums = new ArrayList<>(Arrays.asList(
                23, 12, 54, 23, 6, 7, 2, 45, 565, 21, 3434, 3
        ));

        nums.sort(comparator); // modern way

        nums.forEach(num -> System.out.println("Sorted: " + num));

        //-------------------------------------------------------

        List<StudentData> students = new ArrayList<>();
        students.add(new StudentData(25, "Brij"));
        students.add(new StudentData(20, "Amit"));
        students.add(new StudentData(22, "Ramesh"));

        Collections.sort(students);
        students.forEach(System.out::println);

        // Sort by multiple fields
//        students.sort(
//                Comparator.comparing((Student s) -> s.name)
//                        .thenComparing(s -> s.age)
//        );

        // Reverse sorting
//        students.sort(Comparator.comparing((Student s) -> s.name).reversed());

        //Method reference (cleanest)
        // students.sort(Comparator.comparing(Student::getName));
    }
}