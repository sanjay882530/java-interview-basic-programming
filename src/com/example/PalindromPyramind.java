package com.example;

public class PalindromPyramind {
	public static void main(String[] args) {

		int row = 6;
		for (int i = 1; i <= row; i++) {

			for (int j = 1; j <= row - i; j++) {

				System.out.print("  ");

			}

			

			for (int j = i - 1; j >= 1; j--) {

				System.out.print(j + " ");

			}
			
			
			for (int j = 2; j <= i; j++) {

				System.out.print(j + " ");

			}
			System.out.println();
		}

	}

}
