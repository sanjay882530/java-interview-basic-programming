package com.example.arrays;

import java.util.Arrays;
//Sum of two element in array and match the target if equal then return element index
public class SumOfTwoElementWithTargetValue {
	public static int[] twoSum(int[] nums, int target) {

		for (int i = 0; i < nums.length - 1; i++) {
			for (int j = 1; j <= nums.length - 1; j++) {
				if (i != j) {
					if ((nums[i] + nums[j]) == target) {

						return new int[] { i, j };
					}

				}
			}
		}

		return new int[] {};

	}

	public static void main(String[] args) {

		int arr[] = { 1,2, 3, 4, 5,6,7,8,9,10 };
		System.out.println(Arrays.toString(twoSum(arr, 8)));
		
	}
}
