package com.example.java8;

public class FindEvenNo {
	
	public static void main(String[] args) {
		
		int [] arr= {4,5,7,8,9,4,67,78,34,99};
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				System.out.println("Even no ="+arr[i]);
			}
		}
		
	}

}
