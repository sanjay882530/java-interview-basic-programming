package com.example;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FindNthHeightSalary {
	
	
	public static void main(String[] args) {
		List<Employee> asList = Arrays.asList(
				new Employee(101, "Alice Smith", "alice@example.com", 75000, "IT"),
		        new Employee(102, "Bob Jones", "bob@example.com", 62000, "HR"),
		        new Employee(103, "Charlie Brown", "charlie@example.com", 85000, "Finance"),
		        new Employee(104, "Diana Prince", "diana@example.com", 95000, "IT"),
		        new Employee(105, "Evan Wright", "evan@example.com", 54000, "Marketing"),
		        new Employee(106, "Fiona Gallagher", "fiona@example.com", 68000, "HR"),
		        new Employee(107, "George Costanza", "george@example.com", 45000, "Sales"),
		        new Employee(108, "Hannah Abbott", "hannah@example.com", 89000, "Finance"),
		        new Employee(109, "Ian Malcolm", "ian@example.com", 110000, "IT"),
		        new Employee(110, "Julia Roberts", "julia@example.com", 89000, "Marketing"));
		
		
		List<Employee> collect = asList.stream()
				.sorted(Comparator.comparingDouble(Employee::salary)
						.reversed()).collect(Collectors.toList());
		//System.out.println(collect);
		
		collect.stream().skip(2)
		.findFirst().map(emp-> "Name:"+emp.name()+ "\nSalary:"+ emp.salary()).ifPresent(System.out:: println);
		
	}
	
	public record Employee(int empId, String name, String email, double salary,String department) {

	}

}
