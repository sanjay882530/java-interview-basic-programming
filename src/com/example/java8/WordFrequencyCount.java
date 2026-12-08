package com.example.java8;

import java.util.Arrays;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordFrequencyCount {
	
	public static void main(String[] args) {
		
		
	String str=	"Ram is a boy, Sita is a girl, both are playing on the graden Ram is on the playing ground";
	
	Arrays.stream(str.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
	.entrySet().forEach(System.out::println);
		
	}

}
