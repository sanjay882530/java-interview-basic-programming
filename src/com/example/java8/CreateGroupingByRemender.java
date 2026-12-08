package com.example.java8;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CreateGroupingByRemender {

	public static void main(String[] args) {

		List<Integer> list = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);

		Map<Integer, List<Integer>> collect = list.stream().collect(Collectors.groupingBy(n -> n % 3));

		System.out.println(collect);

	}

}
