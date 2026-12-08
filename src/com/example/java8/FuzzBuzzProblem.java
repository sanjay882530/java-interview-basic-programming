package com.example.java8;

import java.util.stream.*;
//The FizzBuzz Problem is a classic coding test where you 
//count from 1 to 50 , print "Fizz" for multiples of 3, print "Buzz" for multiples of 5, and print "FizzBuzz" for multiples of both.

class FuzzBuzzProblem {
	public static void printFuzzBuzz(int range) {

		IntStream.rangeClosed(1, range).mapToObj(i -> {
			if (i % 3 == 0 && i % 5 == 0)
				return "FizzBuzz";
			else if (i % 3 == 0)
				return "Fizz";
			else if (i % 5 == 0)
				return "Buzz";
			else
				return String.valueOf(i);
		}).forEach(System.out::println);

	}

	public static void main(String[] args) {

		int range = 50;
		printFuzzBuzz(range);

	}
}