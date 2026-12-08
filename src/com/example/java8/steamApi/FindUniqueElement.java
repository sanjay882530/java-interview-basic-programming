package com.example.java8.steamApi;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindUniqueElement {
	
	public static void main(String[] args) {
		
		
		List<Integer> list = Arrays.asList(12, 131, 43, 12, 24, 23, 34);
		
		List<Integer> list2 = list.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
		.entrySet().stream().filter(x-> x.getValue()==1).map(Map.Entry::getKey).toList();
		
		System.out.println(list2);
	}

}
