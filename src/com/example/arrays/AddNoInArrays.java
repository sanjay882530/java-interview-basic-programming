package com.example.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class AddNoInArrays {
	
	public static void main(String[] args) {

		int[] arr= {1,3,5,3};
		
		//add adjacent elements
		 List<Integer> list = IntStream.rangeClosed(0, arr.length-2).map(y-> arr[y] + arr[y+1] ).boxed().toList();
		 
		 System.out.println(list);
		
		 //Sum even no in arrays
		 int[] arr1= {1,2,3,5,6,9,8};
		 int no = Arrays.stream(arr1).sum();
		 System.out.println("Sum of Even no::"+no);
	}
	

}
