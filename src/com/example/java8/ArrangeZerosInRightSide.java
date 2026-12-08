package com.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ArrangeZerosInRightSide {

	public static void main(String[] args) {

		int arr[] = { 2, 0, 6, 3, 7, 0, -7, -3, 8, 23, 0, 8 };
		
		
		List<Integer> collect = Stream.concat(Arrays.stream(arr).boxed().filter(x-> x!=0), Arrays.stream(arr).boxed().filter(x-> x==0))
		.collect(Collectors.toList());
		
		System.out.println(collect);

	}

}
