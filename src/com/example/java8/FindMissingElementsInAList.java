package com.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class FindMissingElementsInAList {

	
	public static void main(String[] args) {
		
		
		int arr[] = {1,2,3,5,6,7,9,7,5};
		
		List<Integer> collect = Arrays.stream(arr).boxed().collect(Collectors.toList());
		System.out.println(collect);
		 List<Integer> list = IntStream.rangeClosed(1, 9).filter(x-> !collect.contains(x)).boxed().toList();
		 
		 System.out.println("Missing element is:"+ list);
		 
	}
}
