package com.example.design_pattern.creational;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortEmployee {
	
	
	public static void main(String[] args) {
		
		List<Employee> empList=new ArrayList<>();
		
		empList.add(new Employee.Builder(5).name("sanjay").build());
		empList.add(new Employee.Builder(2).name("Manish").build());
		empList.add(new Employee.Builder(1).build());
		empList.add(new Employee.Builder(4).name("sanjiv").build());
		empList.add(new Employee.Builder(3).name("vivek").build());
		
		List<Employee> collect = empList.stream().sorted(Comparator.comparing(Employee::getId).reversed()).collect(Collectors.toList());		
		System.out.println(collect);
		
		
	}

}
