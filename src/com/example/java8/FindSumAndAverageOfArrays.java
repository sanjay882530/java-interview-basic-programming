package com.example.java8;

import java.util.Arrays;

public class FindSumAndAverageOfArrays {

	public static void main(String[] args) {
		// Given an integer array, find sum and average of all elements?
		// Input
		int[] a = new int[] { 45, 12, 56, 15, 24, 75, 31, 89 };
		System.out.println("Sum of a int array is:" + Arrays.stream(a).sum());
		System.out.println("Average of a int array is:" + Arrays.stream(a).average().getAsDouble());
	}
}
