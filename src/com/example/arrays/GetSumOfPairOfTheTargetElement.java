package com.example.arrays;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class GetSumOfPairOfTheTargetElement {

	public static void main(String[] args) {

		// First approach for using java 8

		List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		int target = 8;
		for (int i = 0; i < list1.size(); i++) {
			for (int j = i + 1; j < list1.size(); j++) {

				if (list1.get(i) + list1.get(j) == target) {
					System.out.println("(" + list1.get(i) + ", " + list1.get(j) + ")");
				}
			}
		}
		
		// second approach for using java 8
		 IntStream.range(0, list1.size())
         .forEach(i -> 
             IntStream.range(i + 1, list1.size())
                     .filter(j -> list1.get(i) + list1.get(j) == target)
                     .forEach(j -> 
                         System.out.println(
                             "(" + list1.get(i) + ", " + list1.get(j) + ")"
                         )
                     )
         );
		 
		 
		 // third approach for print list form
		 
		 List<List<Integer>> pairs = IntStream.range(0, list1.size())
	                .boxed()
	                .flatMap(i -> IntStream.range(i + 1, list1.size())
	                        .filter(j -> list1.get(i) + list1.get(j) == target)
	                        .mapToObj(j -> Arrays.asList(list1.get(i), list1.get(j)))
	                )
	                .collect(Collectors.toList());

	        System.out.println(pairs);
	}

}
