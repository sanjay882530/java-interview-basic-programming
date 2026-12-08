package com.example.arrays;

public class LinearSearch {

	public static boolean searchElement(int[] arr, int target) {
		
		boolean status=false;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == target) {
				status=true;
			}
		}
		return status;
	}

	public static void main(String[] args) {

		int[] arr = { 23, 33, 5, 22, 9, 25, 14 };
		int target = 257;
		boolean status = searchElement(arr, target);
		
		if(status) {
			System.out.println("Target element is found.");
		}else {
			System.out.println("Target element is not found.");
		}

	}

}
