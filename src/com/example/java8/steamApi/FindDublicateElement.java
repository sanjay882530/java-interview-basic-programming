package com.example.java8.steamApi;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDublicateElement {

	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(12, 131, 43, 12, 24, 23, 34, 55, 23, 44, 55, 34);
		
		// Dublicate Element are
		list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.filter(x -> x.getValue() > 1).forEach(x -> System.out.println(x.getKey()));
		
		 List<Integer> list2 = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
		.filter(x -> x.getValue() > 1).map(x-> x.getKey()).toList();
		 
		 System.out.println(list2);
		 
		 Map<Object, Long> duplicatesWithCounts = list.stream()
				    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
				    .entrySet().stream()
				    .filter(x -> x.getValue() > 1)
				    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		 
		 System.out.println(duplicatesWithCounts);

	}

}
