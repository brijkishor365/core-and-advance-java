package com.qburst.employee;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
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
                ),

                new Employee(
                        112, "Brij Kishor", 120000,
                        "Tech Lead", "IT",
                        34, "Bangalore",
                        List.of("Java", "Spring Boot", "AWS", "Kafka", "Docker", "Kubernetes")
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
        System.out.println("Highest Salary: " + employees.stream().max(Comparator.comparing(Employee::getSalary)).map(Employee::getName).orElse(null));

        System.out.println(employees.stream().filter(employee -> employee.getDesignation() == "Developer").max(Comparator.comparing(Employee::getSalary)).orElse(null));

        String nameConcat = employees.stream()
                .filter(employee -> employee.getId() == 108 && employee.getDepartment() == "HR")
                .map(employee -> employee.getName() + " ek " + employee.getDesignation() + " hai.").findFirst()
                .orElse("Employee not found!");
        System.out.println("Find by ID: " + nameConcat);

        System.out.println("#######################################################################################");
        System.out.println("##########################     Level 1 — Basic Stream     #############################");
        System.out.println("#######################################################################################");

        // Q1 : Get all employee names.
        List<String> employeeNames = employees.stream()
                .map(Employee::getName)
                .toList();
        System.out.println("All Employee Names List: " + employeeNames);

        // Q2: Find employee whose ID is 107 and print the complete employee.
        Employee findEmployeeById = employees.stream()
                .filter(employee -> employee.getId() == 107)
                .findFirst()
                .orElse(null);
        System.out.println("Find Employee By ID(107): " + findEmployeeById);

        // Q3: Get employee name whose ID is 103.
        String employeeName = employees.stream()
                .filter(employee -> employee.getId() == 103)
                .map(Employee::getName)
                .findFirst()
                .orElse("Employee not found!");
        System.out.println("Get Employee name whose ID(103): " + employeeName);

        // Q4: Get all employees whose salary is greater than 80,000
        List<Employee> employeeSalaryGreaterThan = employees.stream()
                .filter(employee -> employee.getSalary() > 80000)
                .toList();
        System.out.println("Employees whose salary is greater than 80,000: " + employeeSalaryGreaterThan);

        // Q5: Get names of employees whose salary is greater than 80,000
        List<String> employeeSalaryGreaterThanNames = employees.stream()
                .filter(employee -> employee.getSalary() > 80000)
                .map(Employee::getName)
                .toList();
        System.out.println("Employees name whose salary is greater than 80,000: " + employeeSalaryGreaterThanNames);

        // Q6: Find the first employee from the IT department
        Employee findFirstEmpByDepartment = employees.stream()
                .filter(employee -> "IT".equals(employee.getDepartment()))
                .findFirst()
                .orElse(null);
        System.out.println("First employee from the IT department: " + findFirstEmpByDepartment);

        // Q7: Get all employee names from Delhi.
        List<String> employeesFromDelhi = employees.stream()
                .filter(employee -> "Delhi".equals(employee.getCity()))
                .map(Employee::getName)
                .toList();
        System.out.println("Get all employee names from Delhi: " + employeesFromDelhi);

        // Q8: Count employees working in IT
        long empWorkingInIT = employees.stream().filter(employee -> "IT".equals(employee.getDepartment())).count();
        System.out.println("Count employees working in IT: " + empWorkingInIT);

        // Q9: Find employee with the highest salary
        Employee highestSalaryEmp = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);
        System.out.println("Find employee with the highest salary: " + highestSalaryEmp);

        // Q10: Find employee with the lowest salary
        Employee lowestSalaryEmp = employees.stream()
                .min(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);
        System.out.println("Find employee with the lowest salary: " + lowestSalaryEmp);


        System.out.println("#######################################################################################");
        System.out.println("##########################    Level 2 — Interview-level    ############################");
        System.out.println("#######################################################################################");

        // Q11: Find the second-highest salary.
        Double secondHighestSalary = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst().orElse(null);
        System.out.println("Find the second-highest salary: " + secondHighestSalary);

        // Q12: Get the name of the employee having the highest salary.
//        List<Employee> secondHighestSalaryEmployees = employees.stream();
//                .

        // Q13: Get all unique designations.


        System.out.println("#######################################################################################");
        System.out.println("#######################################################################################");


        System.out.println("=================================");
        Integer hcode = "amit".hashCode();
        Integer index = hcode & (16 - 1); // 16 is the initial bucket size of map
        System.out.println("Hashcode: " + hcode);
        System.out.println("Index: " + index);

    }
}
