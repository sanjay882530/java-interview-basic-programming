package com.example.dsa;

public class BubbleSort {

	static void printArray(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			System.out.println(arr[i]);
		}
	}

	public static void main(String[] args) {

		int[] arr = { 13, 4, 8, 1, 2, 9, 10, 12, 19 };

		for (int i = 0; i < arr.length - 1; i++) {

			for (int j = 0; j < arr.length - i - 1; j++) {

				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;

				}

			}
		}

		int searchElement = 9;
		int start = 0;
		int end = arr.length - 1;

		while (start <= end) {
			int mid = (start + end) / 2;
			if (arr[mid] == searchElement) {
				System.out.println("Search element is found the position of:" + mid);
				break;
			} else if (arr[mid] < searchElement) {
				start = mid + 1;
			} else {
				end = mid - 1;
			}

		}

		printArray(arr);
	}

}
