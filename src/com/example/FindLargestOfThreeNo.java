package com.example;

public class FindLargestOfThreeNo {

	public static void main(String[] args) {
		int arr[] = { 102, 95, 91 };
		
		String check=arr[0]>arr[1]? 
				(arr[0]>arr[2]?"First no is largerst":"Third no is largest")
				:arr[1]>arr[2]?"Second no is largest":"Third no is largest";
		System.out.println(check);
	}

}
