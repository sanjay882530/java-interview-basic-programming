package com.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFrequencyOfWord {

	public static void main(String[] args) {

		List<String> listString = Arrays.asList("Sanjay", "Manish", "Deepak", "Aditi", "Sanjay", "Deepak", "Jyoti",
				"Aaradhya", "Kiran", "Aditi");
// each word of frequency count
		listString.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet()
				.stream().forEach(entry -> System.out.println("key=" + entry.getKey() + " value=" + entry.getValue()));
//count length of each words
		listString.stream().distinct().collect(Collectors.toMap(Function.identity(), String::length)).entrySet()
				.stream().forEach(entry -> System.out.println(entry.getKey() + " " + entry.getValue()));

	}

}
