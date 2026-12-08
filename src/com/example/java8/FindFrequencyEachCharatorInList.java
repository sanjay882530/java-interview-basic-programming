package com.example.java8;

import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFrequencyEachCharatorInList {
	
	public static void main(String[] args) {
		String str="hello how are you";
		
		str.chars().mapToObj(ch-> (char) ch).filter(x-> !Character.isWhitespace(x)).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
		.entrySet().stream().filter(x-> x.getValue()>=1).forEach(System.out::println);
	}

}
