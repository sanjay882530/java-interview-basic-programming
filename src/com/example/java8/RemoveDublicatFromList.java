package com.example.java8;

import java.util.Arrays;
import java.util.List;

public class RemoveDublicatFromList {
	public static void main(String[] args) {
		List<Integer> numList=Arrays.asList(7,8,9,22,33,44,55,22,1,11,23,43,33,44);
		
		
		List<Integer> list = numList.stream().distinct().toList();
		
		System.out.println("Befor list:"+numList);
		System.out.println("After dublicate remove list: "+list);
		
	}
	
	
	
	

}
