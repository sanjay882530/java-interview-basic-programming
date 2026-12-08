package com.example.java8.product;

import java.util.List;
import java.util.stream.Collectors;

record Employee(String name, String department, double salary) {

}
//output : IT = [Amit, Sanjay]
//         HR = [Rahul, Jay]
public class GroupEmployeeByDepartment {


    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee("Amit", "IT", 3000),
                new Employee("Rahul", "HR", 22000),
                new Employee("Sanjay", "IT", 23000),
                new Employee("Jay", "HR", 20000)
        );


        employees.stream()
                .collect(Collectors.groupingBy(Employee::department,
                        Collectors.mapping(Employee::name, Collectors.toList())))
                .entrySet().forEach(System.out::println);

        employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.mapping(
                                e -> e.name() + " = " + e.salary(),
                                Collectors.toList()
                        )
                ))
                .forEach((dept, list) -> System.out.println(dept + " -> " + list));


    }
}
