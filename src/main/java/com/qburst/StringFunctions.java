package com.qburst;

public class StringFunctions {
    public static void main(String[] args) {
        String str = "Hello world! how are you?";

        System.out.println("String Length: " + str.length());

        System.out.println("Character Index At: " + str.charAt(6));

        String a = "hello";
        String b = "hello";
        System.out.println("str.equals(str2): " + a.equals(b));

        String a1 = "Hello";
        String b1 = "hello";
        System.out.println("str.equals(str2): " + a1.equalsIgnoreCase(b1));

        String a2 = "Apple";
        String b2 = "Banana";
        System.out.println("str.compareTo(str2): " + a2.compareTo(b2));

        System.out.println("substring(): " + str.substring(7, 10));

        String reverse = new StringBuilder(str).reverse().toString();
        System.out.println(reverse);
    }
}
