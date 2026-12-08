package com.example.oneshort;

import java.util.Arrays;
import java.util.Comparator;

public class SecondLargestElement {

	public static void main(String[] args) {

		int[] arr = { 23, 3, 4, 26, 12, 33 };

		int num = Arrays.stream(arr).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);
		System.out.println(num);

	}

}
