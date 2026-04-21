package com.qburst;

public class Student {
    private int id;
    private String name;
    private int age;

    final String defaultBook = "Science";

    public static String schoolname;

    static {
        System.out.println("Assigning static variables...");
        schoolname = "Allen house";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


}
