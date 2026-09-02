package com.qburst.java17;

public class PatternMatching {
    public static void main(String[] args) {

        Object obj = "Hello!";
//        Object obj = 122;
//        Object obj = 12.3;

        // Pattern matching for instanceof
        if (obj instanceof String s) {
            System.out.println("Length: " + s.length());
        }

        switch (obj) {
            case Integer i -> System.out.println("Integer: " + i);

            case String s -> System.out.println("String: " + s);

            default -> System.out.println("Others");
        }
    }
}
