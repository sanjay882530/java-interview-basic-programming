package com.example.java8.steamApi;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class CollectionTest {

	
	public static void main(String[] args) {
		
		
		List<Integer> asList = Arrays.asList(7,9,2,4,52,3,33);
		
		
		Collections.sort(asList);
		int status = Collections.binarySearch(asList, 2);
		if(status>=0) {
		
			System.out.println(" Target element is found on position "+ status);
		}else {
			System.out.println(" Target element is found not fount");
		}
		
	
		System.out.println(asList);
		
		Collections.reverse(asList);
		
		System.out.println(asList);
		
	}
}
