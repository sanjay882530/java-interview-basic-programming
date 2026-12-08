package com.example.java8;

import java.util.List;
import java.util.function.Predicate;

public class PredicateTest {

	public static void main(String[] args) {
		// wap to check given string array with start with "A" names

		List<String> listString = List.of("Sanjay", "Deepak", "Pawan", "Aditi", "Suman", "Ankit");

		Predicate<String> p = name -> name.startsWith("A");
		

		for (String s : listString) {
			if (p.test(s) == true) {
				System.out.println(s);
			}
		}

		List<String> list = listString.stream().filter(name -> name.startsWith("A")).toList();

		System.out.println(list);
	}
}
