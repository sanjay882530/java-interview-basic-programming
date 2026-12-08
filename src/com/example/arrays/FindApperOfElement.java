package com.example.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindApperOfElement {
	public static List<Integer> majorityElement(int[] nums) {

		int candidate1 = 0;
		int candidate2 = 0;
		int count1 = 0;
		int count2 = 0;

		// Find candidates
		for (int num : nums) {

			if (num == candidate1) {
				count1++;
			} else if (num == candidate2) {
				count2++;
			} else if (count1 == 0) {
				candidate1 = num;
				count1 = 1;
			} else if (count2 == 0) {
				candidate2 = num;
				count2 = 1;
			} else {
				count1--;
				count2--;
			}
		}

		// Verify candidates
		count1 = 0;
		count2 = 0;

		for (int num : nums) {
			if (num == candidate1) {
				count1++;
			}
			if (num == candidate2) {
				count2++;
			}
		}

		List<Integer> result = new ArrayList<>();
		int n = nums.length;

		if (count1 > n / 3) {
			result.add(candidate1);
		}

		if (candidate2 != candidate1 && count2 > n / 3) {
			result.add(candidate2);
		}

		return result;
	}

	public static void main(String[] args) {

		int arr[] = {1, 2, 2, 3, 3, 3, 4};
		List<Integer> majorityElement = majorityElement(arr);

		System.out.println(majorityElement);

		// second approach
		
		List<Integer> collect = Arrays.stream(arr)
		        .boxed()
		        .collect(Collectors.groupingBy(
		                Function.identity(),
		                Collectors.counting()))
		        .entrySet()
		        .stream()
		        .filter(entry -> entry.getValue() > arr.length / 3)
		        .map(Map.Entry::getKey)
		        .toList();

		for (int value : collect) {
			System.out.println(value);
		}
		
		
	}
}
