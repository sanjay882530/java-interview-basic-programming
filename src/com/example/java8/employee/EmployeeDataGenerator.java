package com.example.java8.employee;

import java.util.Arrays;
import java.util.List;



public class EmployeeDataGenerator {
	
	public static List<Employee> generate(){
		
		List<Employee> asList = Arrays.asList(
				new Employee(101,"sanjay", "IT", 60000,"Male"),
				new Employee(102,"arup", "Full Stack", 80000,"Male"),
				new Employee(103,"deepak", "HR", 90000,"Male"),
				new Employee(104,"pallab", "Sales", 55555,"Male"),
				new Employee(105,"sovik", "IT", 45555,"Male"),
				new Employee(106,"manjeet", "HR", 73888,"Male"),
				new Employee(107,"rahul", "QA", 24987,"Male"),
				new Employee(108,"dilip", "IT", 98998,"Male"),
				new Employee(109,"rupam", "Front End", 676737,"Male"),
				new Employee(110,"kriti", "Front End", 9988,"Female"),
				new Employee(111,"palumi", "Sales", 55555,"Male"),
				new Employee(112,"saurav", "IT", 45555,"Male"),
				new Employee(113,"mohit", "HR", 73888,"Male"),
				new Employee(114,"raj", "QA", 24987,"Male"),
				new Employee(115,"deepmala", "IT", 98998,"Male"),
				new Employee(116,"raghuwar", "Front End", 676737,"Male"),
				new Employee(117,"sohil", "Front End", 9988,"Female"),
				new Employee(118,"kiriti", "Sales", 55555,"Male"),
				new Employee(119,"kausik", "IT", 45555,"Male"),
				new Employee(120,"sarul", "HR", 73888,"Male"),
				new Employee(121,"ramlal", "QA", 24987,"Male"),
				new Employee(122,"deepshikha", "IT", 98998,"Male"),
				new Employee(123,"Anil", "Front End", 676737,"Male"),
				new Employee(124,"komal", "Front End", 9988,"Female"),
				new Employee(125,"karanti", "IT", 98999,"Female"));
		
		
		return asList;
	}

}
