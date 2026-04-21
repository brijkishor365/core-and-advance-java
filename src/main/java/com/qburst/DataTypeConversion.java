package com.qburst;

import java.util.ArrayList;
import java.util.List;

public class DataTypeConversion {
    public static void main(String[] args) {

        System.out.println("1. Widening (Implicit / Automatic Type Conversion)");
        System.out.println("Small datatype → Bigger datatype, Done automatically by Java, No data loss");

        byte b1 = 10;
        int i1 = b1;   // byte to int
        long l1 = i1;  // int to long
        float f1 = l1; // long to float
        double d1 = f1; // float to double

        System.out.println("byte: " + b1);
        System.out.println("int: " + i1);
        System.out.println("long: " + l1);
        System.out.println("float: " + f1);
        System.out.println("double: " + d1);

        System.out.println();
        System.out.println("------------------------------------------------------------------------------");

        System.out.println("2. Narrowing (Explicit Type Conversion / Casting)");
        System.out.println("Bigger datatype → Smaller datatype, Must use casting, Possible data loss");

        double d2 = 100.75;

        float f2 = (float) d2;
        long l2 = (long) f2;
        int i2 = (int) l2;
        byte b2 = (byte) i2;

        System.out.println("double: " + d2);
        System.out.println("float: " + f2);
        System.out.println("long: " + l2);
        System.out.println("int: " + i2);
        System.out.println("byte: " + b2);

        System.out.println();
        System.out.println("------------------------------------------------------------------------------");

        System.out.println("3. Data Loss Example");

        int num3 = 130;

        // byte range is –128 to 127 → overflow will happen
        byte b3 = (byte) num3;

        System.out.println("Original int: " + num3);
        System.out.println("After byte conversion: " + b3);

        System.out.println();
        System.out.println("------------------------------------------------------------------------------");

        System.out.println("ASCII Range: Uppercase (A-Z): 65–90, Lowercase (a-z): 97–122, Digits (0-9): 48–57, Space: 32");
        System.out.println("4. Character and Integer Conversion");

        char ch4 = 'A';

        // char → int (Unicode value)
        int ascii4 = ch4;

        System.out.println("Character: " + ch4);
        System.out.println("ASCII value: " + ascii4);

        // int → char
        char newChar4 = (char) 66;
        System.out.println("Converted char: " + newChar4);

        System.out.println();
        System.out.println("------------------------------------------------------------------------------");

        System.out.println("5. Type Promotion in Expressions");

        byte a5 = 10;
        byte b5 = 20;

        // Result will be int, not byte
        int result5 = a5 + b5;

        System.out.println("Result: " + result5);

        System.out.println();
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("Parsing String → int, double, boolean");

        String strInt = "123";
        int num = Integer.parseInt(strInt);
        System.out.println(strInt + " String to Int: " + num);

        String strDbl = "13.23";
        double dbl = Double.parseDouble(strDbl);
        System.out.println(strDbl + " String to Double: " + dbl);

        String strBln = "true";
        boolean bln = Boolean.parseBoolean(strBln);
        System.out.println(strBln + " String to Boolean: " + bln);

        System.out.println();
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("Parsing int, double, boolean → String");

        int num2 = 123124;
        double dbl2 = 13.45;
        boolean bool2 = true;

        String num2str = String.valueOf(num2);
        String dbl2str = String.valueOf(dbl2);
        String bool2str = String.valueOf(bool2);

        System.out.println(num2str);
        System.out.println(dbl2str);
        System.out.println(bool2str);

        System.out.println();
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("Wrapper Class Conversions (Integer, Double, etc.), (collections cannot store primitive types.)");
        System.out.println("Primitive → Wrapper");

        int role = 13122;
        double price = 123.42;
        Integer intObjRole = Integer.valueOf(role);
        Double doubleObjectPrice = Double.valueOf(intObjRole);
        System.out.println(intObjRole);
        System.out.println(doubleObjectPrice);

        System.out.println("Wrapper → Primitive");

        int roleint = intObjRole.intValue();
        double dblprice = doubleObjectPrice.doubleValue();
        System.out.println(roleint);
        System.out.println(dblprice);

        List<Integer> marks = new ArrayList<>();
        marks.add(34);
        marks.add(20);
        marks.add(40);
        marks.add(24);
        marks.addFirst(111);


        System.out.println("Marks: " + marks);
    }
}