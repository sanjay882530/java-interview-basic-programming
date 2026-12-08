package com.example.java8.employee;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FilterEmployeeByDepartmentAndSortByName {

	public static void main(String[] args) {

		/*
		 * The question is.. 1. Group employees by department. 2. Sort employee names in
		 * ascending order. 3. Sort salaries in descending order.
		 */
		List<Employee> list = EmployeeDataGenerator.generate();

		Map<String, List<Employee>> collect = list.stream()
				.collect(Collectors.groupingBy(Employee::department,
						Collectors.collectingAndThen(Collectors.toList(),
								employees -> employees
										.stream().sorted(Comparator.comparing(Employee::name)
												.thenComparing(Employee::salary, Comparator.reverseOrder()))
										.toList())));

		System.out.println(collect);

		System.out.println();
		Map<String, List<Employee>> collect2 = list.stream()
				.collect(Collectors.groupingBy(Employee::department, Collectors.collectingAndThen(Collectors.toList(),
						employee -> employee.stream().sorted(Comparator.comparing(Employee::name)
								.thenComparingDouble(Employee::salary).reversed()).toList())));

		System.out.println(collect2);
	}

}
