package com.example.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortEmployeeListBySalary {
	
	public static void main(String[] args) {
		List<Employee> asList = Arrays.asList(
	            new Employee(1, "sanjay", 70000.0),
	            new Employee(4, "Palash", 70000.0),
	            new Employee(2, "Ajit", 60000.0),
	            new Employee(3, "Jyoti", 80000.0)
	        );
		
           List<Employee> sortList=asList.stream().sorted(Comparator.reverseOrder()).toList();
           System.out.println("Employee List sorted by salary is:"+sortList); 
           
	}

}

class Employee implements Comparable<Employee> {
    private int empId;
    private String name;
    private double salary;
    public Employee(int empId, String name, double salary){
        this.empId=empId;
        this.name=name;
        this.salary=salary;
    }
    
    public Employee(){
        
    }
    
    @Override
    public String toString() {
        return "{" + "empId=" + empId + ", Name='" + name + "', Salary=" + salary + "}";
    }
    
    

    @Override
    public int compareTo(Employee other) {
        return Double.compare(this.salary, other.salary);
    }
}
