package com.example.java8;

import java.util.stream.IntStream;

public class FindFirstTenNaturalNo {
public static void main(String[] args) {
	IntStream.rangeClosed(1, 10).forEach(System.out::println);
	
	//add ten natural no
	int sum = IntStream.rangeClosed(1, 10).sum();
	System.out.println("First 10 natural sum is:"+sum);
}
}
