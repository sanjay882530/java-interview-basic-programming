package com.example.java8;

import java.util.Arrays;
import java.util.List;

public class FlatMapExample {

	public static void main(String[] args) {

		List<List<Integer>> listGroup = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(4, 5, 6),
				Arrays.asList(8, 9, 10));
		
		
		List<Integer> list = listGroup.stream().flatMap(List::stream).toList();
		
		System.out.println(list);
	}

}
