package com.example.dsa.leetcode;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Problem4FindMediam {

	public static void main(String[] args) {

		int[] arr = { 1, 2 };
		int[] arr2 = { 3, 4, 5, 6 };

		List<Integer> list = Stream.of(arr, arr2).flatMapToInt(Arrays::stream).boxed().sorted().toList();

		int size = list.size();
		int mid = size / 2;
		if (size % 2 == 0) {

			double median = (list.get(mid - 1) + list.get(mid)) / 2.0;

			System.out.println(median);
		} else {
			System.out.println(list.get(mid));
		}
	}

}
