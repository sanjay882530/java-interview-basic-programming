package com.example.java8.employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindHighestSalaryByGivenDepartment {

	public static void main(String[] args) {

		List<Employee> list = EmployeeDataGenerator.generate();

		Map<String, Optional<Employee>> collect = list.stream().filter(emp -> emp.department().equals("IT")).collect(
				Collectors.groupingBy(Employee::department, Collectors.maxBy(Comparator.comparing(Employee::salary))));

		collect.forEach((s, emp) -> System.out.println(s + " " + emp.get().salary()));
		
		
	}

}
