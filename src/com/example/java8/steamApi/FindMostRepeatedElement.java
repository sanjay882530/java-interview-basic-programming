package com.example.java8.steamApi;

import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindMostRepeatedElement {
	
	public static void main(String[] args) {
		
		
		List<Integer> list = Arrays.asList(12, 131, 43, 12, 24,43,24, 23,24, 34,12,24);
		list.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().filter(x-> x.getValue()>2).forEach(System.out::println);
	}

}
