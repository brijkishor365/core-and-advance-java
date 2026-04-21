package com.qburst;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Anonymous an = new Anonymous(){
            public void display() {
                System.out.println("Override Anonymous class display method");
            }
        };

        an.display();

        StatusCodes[] scodes = StatusCodes.values();

        for (StatusCodes scode : scodes) {
            System.out.println(scode.ordinal() + ": " + scode.getCode());
        }

        StudentCard studentCard1 = (x, y) -> x + y;
        System.out.println("Card No: " + studentCard1.getCardNo(10, 22));

        try {
            throw new DefaultException("Some error");
        } catch (DefaultException ex) {
            System.out.println("Something wend wrong! " + ex.getMessage());
        }


        // Remove duplicates from ArrayList
        List<String> students = new LinkedList<>(Arrays.asList("A", "B", "B", "D", "D", "A", "E"));
        Set<String> uniqueStudents = new HashSet<>(students);
        System.out.println("Unique Students: " + uniqueStudents);

        // Covert HashSet to LinkedList convert
        List<String> listStudent = new LinkedList<>(uniqueStudents);
        System.out.println("HashSet to LinkedList: " + listStudent);

        // Find Difference
        List<String> courses1 = new ArrayList<>(Arrays.asList("BCA", "BA", "MA", "Phd", "MBA", "BBA", "B-Pharma", "MTech"));
        List<String> courses2 = new ArrayList<>(Arrays.asList("DCA", "BA", "MA"));
        courses1.removeAll(courses2);
        System.out.println("Different Courses: " + courses1);

        // Remove which starts with char
        courses1.removeIf(course -> course.startsWith("M"));
        System.out.println("Remove Course which Starts with: " + courses1);

        // Get Union from 2 sets
        Set<Integer> age1 = new HashSet<>(Arrays.asList(23, 45, 50, 32, 70, 12));
        Set<Integer> age2 = new HashSet<>(Arrays.asList(20, 25, 45, 65, 80, 32));

        Set<Integer> unionAge = new HashSet<>(age1);

        unionAge.addAll(age2);
        System.out.println("Union: " + unionAge);

    }
}