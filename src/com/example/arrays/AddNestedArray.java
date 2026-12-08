package com.example.arrays;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AddNestedArray {

	
	public static void main(String[] args) {
		
		
		int arr[] = {1,2,3,4};
        int arr1[] = {5,8,9,3};
        int arr2[] = {10,11,22,12};
        int arr3[] = {12,43,34,23};

        int[] result = Stream.of(arr, arr1, arr2, arr3)
                .flatMapToInt(Arrays::stream)
                .toArray();

        System.out.println(Arrays.toString(result));
        
        
        
        List<Integer> list=Arrays.asList(4,3,5,6);
        List<Integer> list1=Arrays.asList(4,3,5,6);
        List<Integer> list2=Arrays.asList(4,3,5,6);
        List<Integer> list3=Arrays.asList(4,3,5,6);
        List<String> strList=Arrays.asList("Sanjay","manoj","Deepak","Sujeet");
        
       List<List<? extends Object>> collect = Stream.of(list,list1,list2,list3,strList).collect(Collectors.toList());
       
      System.out.println(collect);
      
      strList.stream().filter(x-> x.equals("Deepak")).forEach(System.out::println);
      
     //second approach
		
		List<int[]> listOf = new ArrayList<>();

		listOf.add(arr);
		listOf.add(arr1);
		listOf.add(arr2);
		listOf.add(arr3);

		for (int[] a : listOf) {
		    System.out.println(Arrays.toString(a));
		}
        
	}
}
