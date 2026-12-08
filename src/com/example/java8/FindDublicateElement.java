package com.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDublicateElement {
	
	public static void main(String[] args) {
		List<Integer> list=Arrays.asList(67,2,33,44,54,32,33,44,90,87);
		list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		.entrySet().stream().filter(entry-> entry.getValue()>1).forEach(entry-> System.out.println(entry.getKey()));
	}

}
