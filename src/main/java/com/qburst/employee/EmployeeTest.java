package com.qburst.employee;

import java.util.*;
import java.util.function.Function;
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
        System.out.println("");

        String empName = employees.stream()
                .filter(employee -> employee.getId() == 110)
                .map(Employee::getName)
                .findFirst()
                .orElse(null);
        System.out.println("Find EmpName by ID: " + empName);
        System.out.println("");

        List<Employee> duplicateEmp = employees.stream()
                .filter(employee -> Objects.equals(employee.getName(), "Pooja"))
                .collect(Collectors.toList());
        System.out.println("Duplicate: Employees: " + duplicateEmp);
        System.out.println("");

        System.out.println("Sort by Employee Name" + employees.stream().sorted(Comparator.comparing(Employee::getName)).toList());
        System.out.println("");

        System.out.println("Highest Salary: " + employees.stream().max(Comparator.comparing(Employee::getSalary)).map(Employee::getName).orElse(null));
        System.out.println("");

        System.out.println(employees.stream().filter(employee -> employee.getDesignation() == "Developer").max(Comparator.comparing(Employee::getSalary)).orElse(null));
        System.out.println("");

        String nameConcat = employees.stream()
                .filter(employee -> employee.getId() == 108 && employee.getDepartment() == "HR")
                .map(employee -> employee.getName() + " ek " + employee.getDesignation() + " hai.").findFirst()
                .orElse("Employee not found!");
        System.out.println("Find by ID: " + nameConcat);
        System.out.println("");

        System.out.println("#######################################################################################");
        System.out.println("##########################     Level 1 — Basic Stream     #############################");
        System.out.println("#######################################################################################");

        // Q1 : Get all employee names.
        List<String> employeeNames = employees.stream()
                .map(Employee::getName)
                .toList();
        System.out.println("All Employee Names List: " + employeeNames);
        System.out.println("");

        // Q2: Find employee whose ID is 107 and print the complete employee.
        Employee findEmployeeById = employees.stream()
                .filter(employee -> employee.getId() == 107)
                .findFirst()
                .orElse(null);
        System.out.println("Find Employee By ID(107): " + findEmployeeById);
        System.out.println("");

        // Q3: Get employee name whose ID is 103.
        String employeeName = employees.stream()
                .filter(employee -> employee.getId() == 103)
                .map(Employee::getName)
                .findFirst()
                .orElse("Employee not found!");
        System.out.println("Get Employee name whose ID(103): " + employeeName);
        System.out.println("");

        // Q4: Get all employees whose salary is greater than 80,000
        List<Employee> employeeSalaryGreaterThan = employees.stream()
                .filter(employee -> employee.getSalary() > 80000)
                .toList();
        System.out.println("Employees whose salary is greater than 80,000: " + employeeSalaryGreaterThan);
        System.out.println("");

        // Q5: Get names of employees whose salary is greater than 80,000
        List<String> employeeSalaryGreaterThanNames = employees.stream()
                .filter(employee -> employee.getSalary() > 80000)
                .map(Employee::getName)
                .toList();
        System.out.println("Employees name whose salary is greater than 80,000: " + employeeSalaryGreaterThanNames);
        System.out.println("");

        // Q6: Find the first employee from the IT department
        Employee findFirstEmpByDepartment = employees.stream()
                .filter(employee -> "IT".equals(employee.getDepartment()))
                .findFirst()
                .orElse(null);
        System.out.println("First employee from the IT department: " + findFirstEmpByDepartment);
        System.out.println("");

        // Q7: Get all employee names from Delhi.
        List<String> employeesFromDelhi = employees.stream()
                .filter(employee -> "Delhi".equals(employee.getCity()))
                .map(Employee::getName)
                .toList();
        System.out.println("Get all employee names from Delhi: " + employeesFromDelhi);
        System.out.println("");

        // Q8: Count employees working in IT
        long empWorkingInIT = employees.stream().filter(employee -> "IT".equals(employee.getDepartment())).count();
        System.out.println("Count employees working in IT: " + empWorkingInIT);
        System.out.println("");

        // Q9: Find employee with the highest salary
        Employee highestSalaryEmp = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);
        System.out.println("Find employee with the highest salary: " + highestSalaryEmp);
        System.out.println("");

        // Q10: Find employee with the lowest salary
        Employee lowestSalaryEmp = employees.stream()
                .min(Comparator.comparingDouble(Employee::getSalary))
                .orElse(null);
        System.out.println("Find employee with the lowest salary: " + lowestSalaryEmp);
        System.out.println("");

        System.out.println("#######################################################################################");
        System.out.println("##########################    Level 2 — Interview-level    ############################");
        System.out.println("#######################################################################################");

        // Q11: Find the second-highest salary.
        Double secondHighestSalary = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst().orElse(0.0);
        System.out.println("Find the second-highest salary: " + secondHighestSalary);
        System.out.println("");

        // Find second-highest salary employee
        double secondHighestSalary1 = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(0.0);

        List<Employee> secondHighestSalaryEmployees = employees.stream()
                .filter(employee -> employee.getSalary() == secondHighestSalary1)
                .toList();

        Employee secondHighestSalEmp = employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .skip(1)
                .findFirst()
                .orElse(null);

        System.out.println("Second Highest Salary Employee: " + secondHighestSalEmp);
        System.out.println("");

        // Q12: Get the name of the employee having the highest salary.
        String highestSalaryEmployeeName = employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary))
                .map(Employee::getName)
                .orElse(null);
        System.out.println("Highest Salary Name: " + highestSalaryEmployeeName);
        System.out.println("");

        // Q13: Get all unique designations.
        List<String> uniqueDesignations = employees.stream()
                .map(Employee::getDesignation)
                .distinct()
                .toList();
        System.out.println("Employee unique designations: " + uniqueDesignations);
        System.out.println("");

        // Q14: Count employees by designation.
        Map<String, Long> empByDesignation = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDesignation,
                        Collectors.counting()
                ));
        System.out.println("Employees count By Designation: " + empByDesignation);
        System.out.println("");

        // Q15: Count employees by department.
        Map<String, Long> empByDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.counting()
                ));
        System.out.println("Employees count by department: " + empByDepartment);
        System.out.println("");

        // Q16: Find average salary of all employees.
        double empAvgSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
        System.out.println("Average salary of all employees: " + empAvgSalary);
        System.out.println("");

        // Q17: Find average salary of employees from IT.
        OptionalDouble itEmpAvgSalary = employees.stream()
                .filter(employee -> "IT".equals(employee.getDepartment()))
                .mapToDouble(Employee::getSalary)
                .average();
        System.out.println("Average salary of employees from IT: " + itEmpAvgSalary);
        System.out.println("");

        // Q18: Find the highest-paid employee from IT.
        Employee itHighestPaidEmp = employees.stream()
                .filter(employee -> "IT".equals(employee.getDepartment()))
                .max(Comparator.comparing(Employee::getSalary))
                .orElse(null);
        System.out.println("Highest-paid employee from IT: " + itHighestPaidEmp);
        System.out.println("");

        // Q19: Find employees whose name starts with "A".
        List<Employee> employeeListWithNameStart = employees.stream()
                .filter(employee -> employee.getName().startsWith("A"))
                .collect(Collectors.toList());
        System.out.println("Employees whose name starts with \"A\": " + employeeListWithNameStart);
        System.out.println("");

        // Q20: Sort employees by salary ascending.
        List<Employee> employeeListWithSalAsc = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .toList();
        System.out.println("Sort employees by salary ascending: " + employeeListWithSalAsc);
        System.out.println("");

        // Q21: Sort employees by salary descending.
        List<Employee> employeeListWithSalDesc = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .toList();
        System.out.println("Sort employees by salary descending: " + employeeListWithSalDesc);
        System.out.println("");

        System.out.println("#######################################################################################");
        System.out.println("#####################    Level 3 — Strong interview questions    ######################");
        System.out.println("#######################################################################################");

        // Q22: Find the second highest-paid employee.
        double secondHighestPaidEmpSal = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(0.0);

        Employee secondHighestPaidEmp = employees.stream()
                .filter(employee -> employee.getSalary() == secondHighestPaidEmpSal)
                .findFirst()
                .orElse(null);
        System.out.println("Second Highest Paid Employee: " + secondHighestPaidEmp);
        System.out.println("");

        // Q23: Find the highest-paid employee in each department.
        Map<String, Optional<Employee>> highestPaidEmpInEachDepartment = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
                ));
        System.out.println("Highest-paid employee in each department: " + highestPaidEmpInEachDepartment);
        System.out.println("");

        // Q24: Group employees by designation.
        // Developer → [Aman, Neha, Anjali, Pooja]
        // Tester    → [Suman, Vikas]

        Map<String, List<String>> groupEmpByDes = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDesignation,
                        Collectors.mapping(
                                Employee::getName,
                                Collectors.toList()
                        )
                ));
        System.out.println("Group employees names by designation: " + groupEmpByDes);
        System.out.println("");

        // Q24 B: Group employees by designation.
        // Developer → [Aman, Neha, Anjali, Pooja]
        // Tester    → [Suman, Vikas]

        Map<String, List<Employee>> groupEmpByDes1 = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDesignation,
                        Collectors.toList() // can be removed/ its optional
                ));
        System.out.println("Group employees by designation: " + groupEmpByDes1);
        System.out.println("");

        // Q25: Group employees by city.
        Map<String, List<Employee>> groupedByCity = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getCity,
                        Collectors.toList()
                ));
        System.out.println("Group employees by city: " + groupedByCity);
        System.out.println("");

        // Q26: Find employees who have "Kafka" skill.
        List<Employee> empWithSkills = employees.stream()
                .filter(employee -> employee.getSkills().contains("Kafka"))
                .collect(Collectors.toList());
        System.out.println("Employees who have \"Kafka\" skill: " + empWithSkills);
        System.out.println("");

        // Q27: Get all unique skills used by employees.
        List<String> empUniqueSkills = employees.stream()
                .flatMap(employee -> employee.getSkills().stream())
                .distinct()
                .toList();
        System.out.println("All unique skills used by employees: " + empUniqueSkills);
        System.out.println("");

        // Get Employee average salary in each department
        Map<String, Double> empAvgSalInEachDepartment = employees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)
                        )
                );
        System.out.println("Employee average salary in each department: " + empAvgSalInEachDepartment);
        System.out.println("");

        System.out.println("#######################################################################################");
        System.out.println("########################     Level 4 — flatMap() practice     #########################");
        System.out.println("#######################################################################################");

        // Q28: Get all skills from all employees.
        List<String> empAllSkills = employees.stream()
                .flatMap(employee -> employee.getSkills().stream())
                .distinct()
                .toList();
        System.out.println("All skills from all employees: " + empAllSkills);

        // Q29: Get unique skills sorted alphabetically.
        List<String> allSkillsSorted = employees.stream()
                .flatMap(employee -> employee.getSkills().stream())
                .distinct()
                .sorted()
                .toList();
        System.out.println("Unique skills sorted alphabetically: " + allSkillsSorted);

        // Q30: Find employees who know both Java and Kafka.
        List<Employee> empWithSkillSet = employees.stream()
                        .filter(employee -> employee.getSkills().containsAll(List.of("Java", "Kafka")))
                                .toList();
        System.out.println("Employees who know both Java and Kafka: " + empWithSkillSet);

        System.out.println("");
        System.out.println("");
        System.out.println("#######################################################################################");
        System.out.println("#######################################################################################");

//        System.out.println("=================================");
//        Integer hcode = "amit".hashCode();
//        Integer index = hcode & (16 - 1); // 16 is the initial bucket size of map
//        System.out.println("Hashcode: " + hcode);
//        System.out.println("Index: " + index);

        Double secondHighSal = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println(secondHighSal);

        // sort employees by their salary in descending order
//
//        List<Employee> sortedBySalDesc = employees.stream()
//                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
//                .collect(Collectors.toList());
//
//        System.out.println("Sorted By Their Salary: " + sortedBySalDesc);


        // Find highest paid employee in each department
//        Map<String, Optional<Employee>> highestPaidEmpInEachDepart = employees.stream()
//                .collect(Collectors.groupingBy(
//                        Employee::getDepartment,
//                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))
//                ));
//
//        System.out.println("Find highest paid employee in each department: " + highestPaidEmpInEachDepart);
    }
}
