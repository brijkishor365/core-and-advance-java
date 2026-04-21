package com.qburst.collection;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Logger;

public class LinkedListCollection {

    Logger logger = Logger.getLogger(getClass().getName());
    
    public static void main(String[] args) {

        // Create LinkedList
        List<Integer> ages = new LinkedList<>();
        List<Integer> ages2 = new LinkedList<>();

        // add()
        ages.add(40);
        ages.add(20);
        ages.add(24);
        ages.add(90);
        ages.add(25);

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

        // forEach (Java 8)
        ages.forEach(age -> System.out.println("Age: " + age));

        // -------------------------------
        // LinkedList specific operations
        // -------------------------------

        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.add(10);
        linkedList.add(20);
        linkedList.add(30);

        // addFirst()
        linkedList.addFirst(5);

        // addLast()
        linkedList.addLast(40);

        System.out.println("LinkedList: " + linkedList);

        // getFirst()
        System.out.println("First element: " + linkedList.getFirst());

        // getLast()
        System.out.println("Last element: " + linkedList.getLast());

        // removeFirst()
        linkedList.removeFirst();

        // removeLast()
        linkedList.removeLast();

        System.out.println("After removing first and last: " + linkedList);

        // peek()
        System.out.println("Peek: " + linkedList.peek());

        // poll()
        System.out.println("Poll: " + linkedList.poll());

        System.out.println("After poll: " + linkedList);

        // clear()
        // linkedList.clear();
    }
}