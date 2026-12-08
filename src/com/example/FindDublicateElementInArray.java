package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDublicateElementInArray {
	
	public static void main(String[] args) {
		
		
		
		int[] arr= {3,5,6,3,5,67,7,8,2,3,4};
		
	 List<Integer> collect = Arrays.stream(arr).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		.entrySet().stream().filter(x-> x.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList());
	 System.out.println(collect);
		
	}

}
