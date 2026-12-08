         package com.example;

public class CheckNoIsArmstrong {

	public static boolean checkNoIsArmstrong(int num) {

		int temp = num;
		int count = 0;
		int sum = 0;

		while (temp > 0) {

			temp = temp / 10;
			count++;
		}

		temp = num;

		while (temp > 0) {

			int remender = temp % 10;
			sum = (int) (sum + Math.pow(remender, count));
			temp = temp / 10;
		}

		return num == sum;

	}

	public static void main(String[] args) {

		int no = 153;
		boolean check = checkNoIsArmstrong(no);
		if (check) {

			System.out.println("Given no is Armstrong");
		} else {
			System.out.println("Given no is not a Armstrong");
		}

	}

}
