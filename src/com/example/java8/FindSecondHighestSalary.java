package com.example.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FindSecondHighestSalary {
	
	public static void main(String[] args) {
		
		List<Integer> salaryList=Arrays.asList(2000,4000,3000,7000,5000,9000);
		
		
		Optional<Integer> any = salaryList.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
		System.out.println("Second Highest salary:"+any.get());
		
	}

}
