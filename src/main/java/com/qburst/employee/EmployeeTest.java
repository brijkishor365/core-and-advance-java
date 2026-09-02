package com.qburst.employee;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeTest {
    public static void main(String[] args) {

        List<Employee> employees = List.of(

                new Employee(
                        101, "Aman", 75000,
                        "Developer", "IT",
                        25, "Delhi",
                        List.of("Java", "Spring Boot", "SQL")
                ),

                new Employee(
                        102, "Rohit", 95000,
                        "Senior Developer", "IT",
                        29, "Noida",
                        List.of("Java", "Spring Boot", "Kafka")
                ),

                new Employee(
                        103, "Suman", 60000,
                        "Tester", "QA",
                        24, "Ghaziabad",
                        List.of("Selenium", "Java", "JUnit")
                ),

                new Employee(
                        104, "Priya", 120000,
                        "Tech Lead", "IT",
                        34, "Bangalore",
                        List.of("Java", "Spring Boot", "AWS", "Kafka")
                ),

                new Employee(
                        105, "Neha", 85000,
                        "Developer", "IT",
                        27, "Delhi",
                        List.of("Java", "React", "SQL")
                ),

                new Employee(
                        106, "Vikas", 55000,
                        "Tester", "QA",
                        26, "Noida",
                        List.of("Selenium", "Python")
                ),

                new Employee(
                        107, "Rahul", 150000,
                        "Architect", "IT",
                        38, "Bangalore",
                        List.of("Java", "Microservices", "AWS", "Kafka")
                ),

                new Employee(
                        108, "Anjali", 70000,
                        "Developer", "HR",
                        28, "Pune",
                        List.of("Java", "Spring")
                ),

                new Employee(
                        109, "Karan", 110000,
                        "Manager", "Finance",
                        40, "Mumbai",
                        List.of("Excel", "SQL")
                ),

                new Employee(
                        110, "Pooja", 65000,
                        "Developer", "IT",
                        23, "Delhi",
                        List.of("Java", "Spring Boot")
                ),
                new Employee(
                        111, "Pooja Bewfa", 5000,
                        "Developer", "IT",
                        23, "Delhi",
                        List.of("Java", "Spring Boot")
                )

        );

        System.out.println(employees);

        String empName = employees.stream()
                .filter(employee -> employee.getId() == 110)
                .map(Employee::getName)
                .findFirst()
                .orElse(null);
        System.out.println("Find EmpName by ID: " + empName);

        List<Employee> duplicateEmp = employees.stream()
                .filter(employee -> employee.getName() == "Pooja")
                .collect(Collectors.toList());
        System.out.println("Duplicate: Employees: " + duplicateEmp);

        System.out.println("Sort by Employee Name" + employees.stream().sorted(Comparator.comparing(Employee::getName)).toList());
        System.out.println("Highest Salary: " + employees.stream().min(Comparator.comparing(Employee::getSalary)).map(Employee::getName).orElse(null));

        System.out.println(employees.stream().filter(employee -> employee.getDesignation() == "Developer").max(Comparator.comparing(Employee::getSalary)).orElse(null));


        String nameConcat = employees.stream()
                .filter(employee -> employee.getId() == 1108 && employee.getDepartment() == "HR")
                .map(employee -> employee.getName() + " ek " + employee.getDesignation() + " hai.").findFirst()
                .orElse("Employee not found!");
        System.out.println("Find by ID: " + nameConcat);


        System.out.println("=================================");
        Integer hcode = "amit".hashCode();
        Integer index = hcode & (16 - 1); // 16 is the initial bucket size of map
        System.out.println("Hashcode: " + hcode);
        System.out.println("Index: " + index);

    }
}
