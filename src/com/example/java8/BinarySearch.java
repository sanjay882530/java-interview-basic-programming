package com.example.java8;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
public class BinarySearch {
	
	public static void main(String[] args) {
		int[] arr= {67,7,88,99,33,454,54,33};
		
		List<Integer> list = Arrays.stream(arr).boxed().sorted().toList();
		System.out.println(list);
		int key=88;
		//linear search approach
		 System.out.println("Linear Search: " + list.contains(key));
		//Binary search approach
		int index = Collections.binarySearch(list, key);
		if (index >= 0) {
            System.out.println("Element found at index " + index);
        } else {
            System.out.println("Element not found");
        }
		
	}

}
