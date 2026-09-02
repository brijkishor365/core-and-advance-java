package com.qburst.employee;

import java.util.List;

public class Employee {

    private int id;
    private String name;
    private double salary;
    private String designation;
    private String department;
    private int age;
    private String city;
    private List<String> skills;

    public Employee(int id, String name, double salary,
                    String designation, String department,
                    int age, String city, List<String> skills) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.designation = designation;
        this.department = department;
        this.age = age;
        this.city = city;
        this.skills = skills;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getDesignation() {
        return designation;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public String getCity() {
        return city;
    }

    public List<String> getSkills() {
        return skills;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", designation='" + designation + '\'' +
                ", department='" + department + '\'' +
                ", age=" + age +
                ", city='" + city + '\'' +
                ", skills=" + skills +
                '}';
    }
}
