package com.example;

public class CheckWheterNoIsPrime {

	public static boolean isPrime(int num) {

		if (num < 2)
			return false;
		if (num <= 3)
			return true;

		for (int i = 2; i <= Math.sqrt(num); i++) {
			if (num % i == 0) {
				return false;
			}

		}
		return true;
	}

	public static void main(String[] args) {

		int num = 5;

		System.out.println(isPrime(num));
		
		System.out.println(Math.sqrt(num));
	}

}
