package com.example.java8.steamApi;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class FrequencyOfEveryElement {

	public static void main(String[] args) {
		//Number list
		List<Integer> list = Arrays.asList(12, 131, 43, 12, 24, 23, 34);
		list.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
				.entrySet().stream().forEach(System.out::println);
		
		//String list
		List<String> stringList = Arrays.asList("sanjay", "arup", "sovik", "pallab", "sanjay");

		Map<String, Long> collect = stringList.stream()
				.collect(Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting()))
				.entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
		
		System.out.println(collect);
		
		List<Integer> list1 = new ArrayList<> ();
		list1.add(33);
		
	List list2 =	list1.stream().collect(Collectors.toList());
	list2.add(34);
		
		System.out.println(list2);
	}

}
