package com.example;

import java.util.stream.IntStream;

public class FuzzBuzzExample {
	
	public static void printFuzzBuzz(int range) {
		
		IntStream.rangeClosed(1, range)
        .mapToObj(i -> {
            if (i % 3 == 0 && i % 5 == 0)
                return "FizzBuzz";
            else if (i % 3 == 0)
                return "Fizz";
            else if (i % 5 == 0)
                return "Buzz";
            else
                return String.valueOf(i);
        })
        .forEach(System.out::println);
		
	}
	
	
	public static void main(String[] args) {
		
		int range=50;
		printFuzzBuzz(range);
		
		
	
	}

}
