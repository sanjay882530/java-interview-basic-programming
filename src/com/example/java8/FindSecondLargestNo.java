package com.example.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FindSecondLargestNo {
	
	public static void main(String[] args) {
		
		List<Integer> listArray=Arrays.asList(10,20,78,2,34,56,89,234,653,3,4,5);
		
		
		
		Optional<Integer> any2 = listArray.stream().sorted(Comparator.naturalOrder()).skip(1).findAny();
		System.out.println("Second smallest no="+any2.get());
		
		 Optional<Integer> any = listArray.stream().sorted(Comparator.reverseOrder()).skip(2).findAny();
		 
			System.out.println("Third Largest no="+any.get());
		
	}

}
