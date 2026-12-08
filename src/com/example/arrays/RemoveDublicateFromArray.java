package com.example.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class RemoveDublicateFromArray {

	public static void main(String[] args) {

		int[] nums = { 0, 8, 1, 11, 1, 2, 25, 3, 23, 4 };
		
		
		System.out.println(" Arrays = " + Arrays.toString(nums));

		List<Integer> list = Arrays.stream(nums).boxed().distinct().toList();
		Map<Integer, Long> collect = Arrays.stream(nums).boxed()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		System.out.println(collect);
		List<String> finalList = new ArrayList<>();
		for (Integer i : list) {
			finalList.add(String.valueOf(i));
		}
		
		int arrSize = nums.length;
		int arrD = list.size();
		List<Integer> list2 = IntStream.rangeClosed(1, 100).boxed().toList();
		System.out.println(list2);

		for (int i = 0; i < arrSize - arrD; i++) {
			finalList.add("_");
		}
		System.out.println("Output = " + arrD + ", num = " + finalList);
	}

}
