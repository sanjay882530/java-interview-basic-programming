package com.example.string;

import java.util.Comparator;

public class FindSecondLargestNoInString {

	public static void main(String[] args) {

		String str = "1254622 6623911";

		int secondLargest = str.replace(" ", "").chars().map(Character::getNumericValue).distinct().boxed()
				.sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow();
		
		System.out.println(secondLargest);

	}

}
