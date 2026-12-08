package com.example.java8;

import java.util.Arrays;
import java.util.List;

public class EvenNumber {

	static List<Integer> numList = Arrays.asList(7, 8, 9, 10, 2, 3, 555, 43, 5);

	public static void main(String[] args) {
		// numList.stream() .filter(n -> n%2 == 0).forEach(System.out::println);
		int arr[] = { 7, 8, 9, 10, 2, 3, 555, 43, 5, 88 };
		Arrays.stream(arr).boxed().filter(x -> x % 2 == 0).toList().forEach(System.out::println);

	}
}
