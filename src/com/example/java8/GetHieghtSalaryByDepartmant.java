package com.example.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GetHieghtSalaryByDepartmant {
	
	
	public static void main(String[] args) {
		
		List<Employee> asList = Arrays.asList(
				new Employee(101,"sanjay", "IT", 60000),
				new Employee(101,"arup", "Full Stack", 80000),
				new Employee(101,"deepak", "HR", 90000),
				new Employee(101,"pallab", "Sales", 55555),
				new Employee(101,"sovik", "IT", 345555),
				new Employee(101,"manjeet", "HR", 73888),
				new Employee(101,"rahul", "QA", 24987),
				new Employee(101,"dilip", "IT", 98998),
				new Employee(101,"rupam", "Front End", 676737),
				new Employee(101,"kriti", "Front End", 9988),
				new Employee(101,"deepa", "IT", 66000));
		
		
		Map<String, Optional<Employee>> collect = asList.stream().distinct()
		.collect(Collectors.groupingBy((Employee::department), Collectors.maxBy(Comparator.comparing(Employee::salary))));
		
		collect.entrySet().stream()
		.forEach(emp-> System.out.println("Department="+emp.getKey() +" Salary="+emp.getValue().get().salary()));
		
		asList.stream()
        .collect(Collectors.groupingBy(Employee::department,Collectors.summingDouble(Employee::salary)))
        .entrySet()
        .stream()
        .forEach(x->System.out.println(x.getKey()+" :-> "+x.getValue()));
	}
public record Employee(int empId, String name, String department, double salary) {
	
}
}
