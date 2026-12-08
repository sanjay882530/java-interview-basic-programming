package com.example.arrays;

import java.util.Arrays;

public class FindSecondLargestElement {
	
	
	public static void main(String[] args) {
		
		
		int arr[]= {2,5,9,1,12,45,22,33,11};
		
		Arrays.sort(arr);
		System.out.println("Second Largest no: "+arr[arr.length-2]);
		
		
		
	}
	

}
