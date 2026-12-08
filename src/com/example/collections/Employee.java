package com.example.collections;

import java.util.Comparator;

public class Employee /* implements Comparator<Employee> */ implements Comparable<Employee>{
	
	private int id;
	private String name;
	private Double salary;
	
	public Employee(int id, String name, Double salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	public void setId(int id) {
		this.id=id;
	}
	
	public void setName(String name) {
		
		this.name=name;
		
	}
	
	public void setSalary(Double salary) {
		this.salary=salary;
	}
	
	
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	
	public Double getSalary() {
		return salary;
	}

	@Override
	public int compareTo(Employee o) {
		 if(this.salary >o.salary) {
			 return 1;
		 }else
			 return -1;
	}
	

	/*@Override
	public int compare(Employee o1, Employee o2) {
		
		 if(o1.salary>o2.salary) {
			 return -1;
		 }else if(o2.salary>o1.salary) {
			 return 1;
		 }else {
			 return 0;
		 }*/
	//}
	

}
