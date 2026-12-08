package com.example.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindMostRepeatingWords {
	
	public static void main(String[] args) {
		List<String> listOfStrings =Arrays.asList("Pen", "Eraser", "Note Book",
				"Pen", "Pencil", "Pen", "Note Book", "Pencil");
				listOfStrings.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
				.entrySet()
				.stream()
				.max(Map.Entry.comparingByValue())
				.ifPresent(entery-> System.out.println(entery.getKey() +"  persent in  "+ entery.getValue()+" times"));
	}

}
