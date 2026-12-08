package com.example.oneshort;

import java.util.Arrays;

public class BinarySearch {
	
	public static void main(String[] args) {
		
		int[] arr= {23,4,22,57,87,11,14};
		
		int target=87;
		
		for (int i = 0; i < arr.length; i++) {
			
			for (int j = 1; j < arr.length; j++) {
				
				if(arr[j] < arr[j-1]) {
					int temp=arr[j-1];
					arr[j-1]=arr[j];
					arr[j]=temp;
				}
				
			}
		}
		System.out.println(Arrays.toString(arr));
		int start=0;
		int end=arr.length-1;
		
		while(start<=end) {
			
			int mid=(start+end)/2;
			
			if(target==arr[mid]) {
				System.out.println(" Element is found "+ mid +" index position"); 
				break;
			}else if(target < arr[mid] ) {
				end= mid-1;
			}else if(target > arr[mid]) {
				start= mid+1;
			}
		}
	}

}
