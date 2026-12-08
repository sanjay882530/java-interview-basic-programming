package com.example;

public class PrimeNoPrintOfRange {

	public static void printPrimeNo(int range) {
		for (int i = 2; i < range; i++) {

			boolean isPrime = true;

			for (int j = 2; j < i; j++) {
				if (i % j == 0) {
					isPrime = false;
					break;
				}
			}

			if (isPrime)
				System.out.print(i + " ");

		}
	}

	public static void main(String[] args) {

		printPrimeNo(150);

	}

}
