package com.example;

import java.util.Arrays;
import java.util.List;

public class FebonacciSeries {
	static int num1=0, num2=1, num3=0;
	
	static void generateFebonacciSeries(int num) {
		num=num-2;
		System.out.print(num1 +" "+num2);
		while(num>0) {
			num3=num1+num2;
			num1=num2;
			num2=num3;
			System.out.print(" "+num3);
			num=num-1;
		}
		
	}
	public static void main(String[] args) {
		generateFebonacciSeries(7);
		
		List<String> str=Arrays.asList("sanjay","manjeet","deepak","sonu","geeta");
		System.out.println();
	System.out.println(str.toArray());
	}
	

}
