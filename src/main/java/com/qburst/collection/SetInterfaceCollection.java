package com.qburst.collection;

import java.util.*;

public class SetInterfaceCollection {

    public static void main(String[] args) {

        // 1. Basic HashSet Example
        Set<String> students = new HashSet<>();

        students.add("Vikas");
        students.add("Amit");
        students.add("Ramesh");
        students.add("Sumit");
        students.add("Ashol");
        students.add("Rahul");

        System.out.println("1. Original Set (Unordered): " + students);

        // Duplicate not allowed
        students.add("Amit");
        System.out.println("After adding duplicate 'Amit': " + students);

        // Remove element
        students.remove("Rahul");
        System.out.println("After removing 'Rahul': " + students);

        // Check existence
        System.out.println("Contains 'Vikas'? " + students.contains("Vikas"));

        // Size
        System.out.println("Size: " + students.size());

        // Iterate
        System.out.println("\n2. Iterating using for-each:");
        for (String s : students) {
            System.out.println(s);
        }

        // Iterator
        System.out.println("\n3. Iterating using Iterator:");
        Iterator<String> iterator = students.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 4. Convert Set to List
        List<String> studentList = new ArrayList<>(students);
        System.out.println("\n4. Converted to List: " + studentList);

        // 5. Remove conditionally (Java 8+)
        students.removeIf(name -> name.startsWith("A"));
        System.out.println("\n5. After removing names starting with 'A': " + students);

        // 6. Set Operations (IMPORTANT INTERVIEW)
        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5, 6));

        // Union
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("\n6. Union: " + union);

        // Intersection
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection: " + intersection);

        // Difference
        Set<Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        System.out.println("Difference (set1 - set2): " + difference);

        // 7. Real-world Use Case: Remove duplicates from List
        List<String> duplicateList = Arrays.asList("A", "B", "A", "C", "B");
        Set<String> uniqueSet = new HashSet<>(duplicateList);
        System.out.println("\n7. Remove duplicates: " + uniqueSet);

        // 8. Maintain insertion order (LinkedHashSet)
        Set<String> linkedSet = new LinkedHashSet<>();
        linkedSet.add("Z");
        linkedSet.add("A");
        linkedSet.add("M");
        System.out.println("\n8. LinkedHashSet (Ordered): " + linkedSet);

        // 9. Sorted Set (TreeSet)
        Set<Integer> treeSet = new TreeSet<>();
        treeSet.add(50);
        treeSet.add(10);
        treeSet.add(30);
        System.out.println("\n9. TreeSet (Sorted): " + treeSet);

        // 10. Null handling
        Set<String> nullSet = new HashSet<>();
        nullSet.add(null);
        nullSet.add(null); // ignored
        System.out.println("\n10. Null in HashSet: " + nullSet);

        // 11. Clear Set
        students.clear();
        System.out.println("\n11. After clear(): " + students + " | Is empty? " + students.isEmpty());
    }
}