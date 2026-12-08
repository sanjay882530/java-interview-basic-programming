package com.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindMaximumRepectingElement {

	public static void main(String[] args) {

		//List<Integer> asList = Arrays.asList(8, 4, 8, 9, 3, 6, 4, 5, 65, 6, 8, 2, 5, 6, 90, 8, 4);
		List<Integer> asList = Arrays.asList(8,7,9,7);

		Optional<Integer> map = asList.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.max(Map.Entry.comparingByValue()).map(Map.Entry::getKey);

		System.out.println(map.get());

		asList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream()
				.max(Map.Entry.comparingByValue())
				.ifPresentOrElse(x -> System.out.println(x), () -> System.out.println("No element found"));

		// asList.stream().sorted(Comparator.reverseOrder()).toList().forEach(System.out::println);
	}

}
