package com.example.java8.steamApi;

import java.util.List;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFrequencyAndSortThem {

	
	public static void main(String[] args) {
		
		List<Integer> list= List.of(9,12,4,34,2,5,63,4,7,9);
		
		
		list.stream().collect(Collectors.groupingBy(Function.identity(),TreeMap::new,Collectors.counting())).entrySet()
		.stream().forEach(x-> System.out.println(x.getKey()+" "+x.getValue()));
		
	}
}
