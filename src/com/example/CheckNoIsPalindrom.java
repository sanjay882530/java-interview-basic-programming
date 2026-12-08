package com.example;

public class CheckNoIsPalindrom {

	public static boolean checkNoIsPalindrom(int num) {

		int sum = 0;
		int count = 0;
		int temp = num;

		while (temp > 0) {

			temp = temp / 10;
			count++;
		}

		temp = num;
		while (temp > 0) {
			int rem = temp % 10;
			sum = sum + rem * (int) Math.pow(10, count - 1);

			temp /= 10;
			count--;
		}

		return sum == num;
	}

	public static void main(String[] args) {

		boolean status = checkNoIsPalindrom(23432);

		if (status) {
			System.out.println("Number is palindrom");

		} else {
			System.out.println("Number is not a palindrom");
		}

	}

}
