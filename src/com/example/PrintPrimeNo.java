package com.example;

import java.util.stream.IntStream;

public class PrintPrimeNo {

	public static void main(String[] args) {

		System.out.println("Prime numbers between 1 and 100 are:");

		for (int num = 2; num < 100; num++) {

			boolean flag = true;
			for (int j = 2; j <= Math.sqrt(num); j++) {

				if (num % j == 0) {
					flag = false;
					break;
				}
			}
			if (flag) {
				System.out.print(num + " ");
			}
		}
		System.out.println();

		// in Single line of code
		IntStream.rangeClosed(2, 100)
				.filter(x -> IntStream.rangeClosed(2, (int) Math.sqrt(x)).noneMatch(i -> x % i == 0))
				.forEach(n -> System.out.print(n + " "));

	}

}
