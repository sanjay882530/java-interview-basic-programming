package com.example.java8.employee;

import java.util.List;
import java.util.stream.Collectors;

public class ListAllDepartmentHaveMoreThenFiveEmployee {
	
	public static void main(String[] args) {
		
		List<Employee> list = EmployeeDataGenerator.generate();
		list.stream().collect(Collectors.groupingBy(e-> e.department(), Collectors.counting()))
		.entrySet().stream()
		.filter(x-> x.getValue()>5).forEach(x-> System.out.println(x.getKey() +"= "+ x.getValue()));
		
		
	}

}
