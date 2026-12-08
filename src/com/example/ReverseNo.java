package com.example;

public class ReverseNo {

	public static void main(String[] args) {

		int num = 25352;

		int sum = 0;
		int count = 0;
		int temp = num;

		while (temp > 0) {
			temp = temp / 10;
			count++;
		}
		System.out.println(count);
		temp = num;
		while (temp > 1) {
			int rem = temp % 10;

			sum = sum + rem * (int) Math.pow(10, count-1);
			temp = temp / 10;
			count--;
		}
		System.out.println(sum);

	}

}
