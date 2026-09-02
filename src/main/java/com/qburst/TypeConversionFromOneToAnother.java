package com.qburst;

import java.util.*;
import java.util.stream.Collectors;

public class TypeConversionFromOneToAnother {
    public static void main(String[] args) {

        // **** Array to List ****
        //*******************************

        //object array
        String[] arr = {"amit", "vikas", "rohit", "sudhir"};
        List<String> list = Arrays.asList(arr);
        System.out.println(list);

        // mutable list
        List<String> mutableList = new ArrayList<>(10);
        List<String> mutableList1 = new ArrayList<>(Arrays.asList("A", "B", "C"));
        mutableList.add("Sameer");
        mutableList.add("Aman");
        mutableList.add("Roshan");

        System.out.println(mutableList);
        System.out.println(mutableList1);

        // **** List to Array ****
        //*******************************

        List<String> courses = List.of("Bcom", "MCom", "BCA", "MCA");
        String[] coursesArr = courses.toArray(String[]::new); // Java 11+ style.
        String[] coursesArr2 = courses.toArray(new String[0]);
        System.out.println(Arrays.toString(coursesArr));
        System.out.println(Arrays.toString(coursesArr2));

        // **** List to Set ****
        //*******************************

        List<String> list2 = List.of("Kanpur", "Allahabad", "Varanasi", "Delhi", "Mathura", "Meerapur", "Delhi");
        System.out.println("List: " + list2);

        Set<String> set1 = new HashSet<>(list2);
        set1.add("Lalganj");
        set1.add("Lalapur");
        System.out.println("List to Set: " + set1);

        // preserve insertion order
        Set<String> set2 = new LinkedHashSet<>(list2);
        System.out.println("Preserve Insertion Order: " + set2);

        Set<String> set3 = new TreeSet<>(list2);
        System.out.println("Sorted: " + set3);

        // **** Set to List ****
        //*******************************

        Set<String> set4 = Set.of("A", "G", "C", "F");
        List<String> setToList = new ArrayList<>(set4);
        System.out.println("Set to List: " + setToList);

        // Set to Array
        String[] setArr = set4.toArray(new String[0]);
        System.out.println("Set to Array: " + Arrays.toString(setArr));

        // Array to set
        Set<String> set5 = new HashSet<>(Arrays.asList(setArr));
        System.out.println("Array to Set: " + set5);

        // String to char[]
        String strHello = "Hello! How are you?";
        char[] strChars = strHello.toCharArray();
        System.out.println("String to Chars: " + Arrays.toString(strChars));

        // List<String> → String
        List<String> list7 = List.of("Java", "Spring", "Boot");
        String str = String.join(", ", list7);
        System.out.println("List to string: " + str);

        // String → Array
        String str4 = "Java Spring Boot";
        String[] arr4 = str4.split(" ");
        System.out.println("String to Array: " + arr4);

        List<String> names = List.of("Aman", "Rohit", "Suman");
        Map<String, Integer> map2 = names.stream()
                .collect(Collectors.toMap(
                        name -> name,
                        String::length
                ));
        System.out.println(map2);
    }
}
