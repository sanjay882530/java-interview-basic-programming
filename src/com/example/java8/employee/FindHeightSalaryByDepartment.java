package com.example.java8.employee;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FindHeightSalaryByDepartment {

	public static void main(String[] args) {
		
		List<Employee> list = EmployeeDataGenerator.generate();
        
		
		list.stream()
		       .collect(Collectors.groupingBy(
		               Employee::department,
		               Collectors.maxBy(Comparator.comparing(Employee::salary))
		       ))
		       .forEach((department, employee) ->
		       
		           employee.ifPresent(emp ->
		           
		               System.out.printf("%-12s %-12s %.3f%n",	
		                       department,
		                       emp.name(),
		                       emp.salary())
		           )
		       );
	}

}
