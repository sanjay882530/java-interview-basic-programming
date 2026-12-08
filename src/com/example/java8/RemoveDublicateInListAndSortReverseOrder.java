package com.example.java8;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class RemoveDublicateInListAndSortReverseOrder {
	
	
	public static void main(String[] args) {
		
		
		List<Integer> list = List.of(9,6,7,3,4,6,8);
		
		List<Integer> list2 = list.stream().distinct().sorted(Comparator.reverseOrder()).toList();
		
		System.out.println(list2);
		
		list.stream().collect(Collectors.partitioningBy(x-> x%2==0)).entrySet().forEach(System.out::println);
		
		
		HashMap<Integer, String> hashMap=new HashMap<>();
		hashMap.put(1, "sanjay");
		
		System.out.println(hashMap.hashCode());
		hashMap.put(2, "deepak");
		System.out.println(hashMap.hashCode());
		hashMap.put(3, "manish");
		System.out.println(hashMap.hashCode());
	
		
		 String str="Java programming";
	      str.chars().mapToObj(ch-> (char) ch)
	        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) 
	        .forEach((ch, count) -> System.out.println(ch + " = " + count));
	}

}
