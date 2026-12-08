package com.example;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class FindMissingNo {

	public static void main(String[] args) {

		int[] arr = { 11, 12, 15, 16 };

		int start = arr[0];
		int end = arr[arr.length - 1];

		List<Integer> existingNumbers = Arrays.stream(arr).boxed().toList();

		List<Integer> missingNumbers =
				IntStream.rangeClosed(start, end)
				.filter(x -> !existingNumbers.contains(x))
				.boxed().toList();

		System.out.println("Missing elements are: " + missingNumbers);

	}
}