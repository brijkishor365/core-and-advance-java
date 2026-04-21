package com.qburst.collection;

import java.util.*;

public class ArrayListCollection {

    public static void main(String[] args) {

        // Create list with initial capacity
        List<Integer> ages = new ArrayList<>(10);
        List<Integer> ages2 = new ArrayList<>();

        // add()
        ages.add(40);
        ages.add(20);
        ages.add(24);
        ages.add(90);
        ages.add(25);
        ages.add(34);
        ages.add(2);
        ages.add(87);
        ages.add(56);

        // add(index, element)
        ages.add(1, 99);

        // addAll()
        ages2.add(3234);
        ages2.add(234);
        ages.addAll(ages2);

        System.out.println("List: " + ages);

        // get()
        System.out.println("Element at index 2: " + ages.get(2));

        // set()
        System.out.println("Replaced element: " + ages.set(3, 100));

        // remove(object)
        ages.remove((Object) 90);
        ages.remove(Integer.valueOf(234));

        // remove(index)
        ages.remove(0);

        // contains()
        System.out.println("Contains 24? " + ages.contains(24));

        // size()
        System.out.println("Size: " + ages.size());

        // isEmpty()
        System.out.println("Is empty? " + ages.isEmpty());

        // indexOf()
        System.out.println("Index of 24: " + ages.indexOf(24));

        // lastIndexOf()
        System.out.println("Last index of 24: " + ages.lastIndexOf(24));

        // sort
        Collections.sort(ages);

        // reverse
        Collections.reverse(ages);

        System.out.println("After sort + reverse: " + ages);

        // iterator
        Iterator<Integer> iterator = ages.iterator();
        while (iterator.hasNext()) {
            System.out.println("Iterator value: " + iterator.next());
        }

        // enhanced loop
        for (Integer age : ages) {
            System.out.println("Enhanced Loop ages" + age);
        }

        // forEach (Java 8)
        ages.forEach(age -> System.out.println("forEach loop Age: " + age));

        // Sorting and Reversing
        Collections.sort(ages);
        ages.forEach(age -> System.out.println("Sorted Age: " + age));
        // clear()
         ages.clear();
        System.out.println("Cleared List of ages: " + ages);


        List<String> names = Arrays.asList("Vikas", "Amit", "Rajesh", "Sumit");

        String match = names.stream()
                .filter(n -> n.contains("a"))
                .findFirst()
                .orElse("Not found");

        System.out.println("Match in Names: " + match);

    }
}