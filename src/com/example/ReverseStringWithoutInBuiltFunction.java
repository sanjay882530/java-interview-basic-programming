package com.example;

import java.util.Arrays;
import java.util.stream.Collectors;

public class ReverseStringWithoutInBuiltFunction {

	public static void main(String[] args) {
		//reverse full string
		String str="Java is programming language";
		
		String reverseStr="";
		
		for(int i=str.length()-1;i>=0;i--) {
			reverseStr+=str.charAt(i);
		}
		System.out.println(str);
		System.out.println(reverseStr);
		
		//reverse each word of a string
		
		String collect = Arrays.stream(str.split(" ")).map(x-> new StringBuilder(x).reverse()).collect(Collectors.joining(" "));
		
		System.out.println(collect);
		
	}
}
