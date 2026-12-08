package com.example.java8.employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DepartmentWiseEmployees {

    public static void main(String[] args) {
        List<Employee> employees = EmployeeDataGenerator.generate();

        Map<String, List<Employee>> byDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::department));

        byDepartment.forEach((dept, emps) -> {
            System.out.println(dept);
            emps.forEach(e -> System.out.println("   " + e));
        });
    }
}		