package com.example.java8.employee;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FindMaxSalaryFromEmployeeList {
	
	
	public static void main(String[] args) {
		
		/*
		 * SELECT department_id, MAX(salary) FROM Employee GROUP BY department_id;
		 */
		
		
		List<Employee> list = EmployeeDataGenerator.generate();
		
		Map<String, Double> result = list.stream()
			    .collect(Collectors.groupingBy(
			        Employee::department,
			        LinkedHashMap::new,
			        Collectors.collectingAndThen(
			            Collectors.maxBy(Comparator.comparing(Employee::salary)),
			            e -> e.get().salary()
			        )
			    ));

			result.forEach((department, salary) ->
			    System.out.println(department + " = " + salary)
			);
		
	}

}
