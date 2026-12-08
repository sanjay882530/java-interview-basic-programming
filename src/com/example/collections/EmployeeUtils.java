
package com.example.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EmployeeUtils {

	public static void main(String[] args) {

        List<Employee> employees = new ArrayList<>(
            Arrays.asList(
                new Employee(1, "Sanjay", 12324.0),
                new Employee(2, "Rahul", 15000.0),
                new Employee(3, "Ankit", 17000.0),
                new Employee(4, "Roshni", 11000.0),
                new Employee(5, "Ramesh", 11000.0)
            )
        );
        
        
        

Map<Double, List<Employee>> groupedEmployees =
    employees.stream()
        .collect(Collectors.groupingBy(Employee::getSalary));

groupedEmployees.entrySet()
    .stream()
    .filter(entry -> entry.getValue().size() > 1)
    .forEach(entry -> {
        System.out.println("Salary: " + entry.getKey());

        entry.getValue().forEach(emp ->
            System.out.println(
                emp.getId() + " " +
                emp.getName() + " " +
                emp.getSalary()
            )
        );
    });

       // .stream().filter(x-> x.getValue()>1).forEach(x-> System.out.println(x.getKey()+" "+ x.getValue()));
        // Pass Employee as Comparator
       
    }
}
