package com.example.java8.employee;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DepartmentWiseEmployeeWhoseNameStartWith {
	
	
	
	
	public static void main(String[] args) {
		
		List<Employee> list = EmployeeDataGenerator.generate();
		
		
		Map<String, List<Employee>> collect = list.stream().filter(x-> x.name().toLowerCase().startsWith("s"))
		.collect(Collectors.groupingBy(Employee::department));
		
		collect.forEach((department,emp)->  {
			
		System.out.println( department+"   \n");
		emp.forEach(e -> System.out.println("   " + e));
		
		});
		
		
	}

}
