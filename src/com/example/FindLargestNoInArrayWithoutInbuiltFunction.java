package com.example;

import java.util.Arrays;

public class FindLargestNoInArrayWithoutInbuiltFunction {

	public static void main(String[] args) {

		int arr[] = { 263, 43, 21, 52, 6, 89, 23, 43, 44 };

		for (int i = 0; i < arr.length - 1; i++) {

			for (int j = 0; j < arr.length - 1 - i; j++) {

				if (arr[j] > arr[j + 1]) {
					int temp=arr[j];
					 arr[j]= arr[j+1];
					 arr[j+1]=temp;
				}

			}

		}
		System.out.println(Arrays.toString(arr));

		System.out.println("Largest no in array is: "+arr[arr.length-1]);

	}

}
