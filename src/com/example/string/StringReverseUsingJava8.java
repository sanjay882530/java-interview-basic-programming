package com.example.string;

import java.util.Arrays;
import java.util.stream.Collectors;

public class StringReverseUsingJava8 {
	
	public static void main(String[] args) {
		
		
		String str = "Sanjay Prasad";

				String collect = Arrays.stream(str.split(" "))
		        .map(x -> new StringBuilder(x).reverse().toString()).collect(Collectors.joining(" "));
		System.out.println(collect);
		
		//Full string reverse
		String fullString = new StringBuilder(str)
		        .reverse()
		        .toString();

		System.out.println("Full String value is: " + fullString);
	}

}
