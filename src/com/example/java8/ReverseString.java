package com.example.java8;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ReverseString {
	
	public static void main(String args[]) {
		
		String str="Java is high lavel programming language";
		List<String> collect = Stream.of(str.split(" ")).collect(Collectors.toList());
		Collections.reverse(collect);
		
		System.out.println(String.join(" ", collect));
		
	}

}
