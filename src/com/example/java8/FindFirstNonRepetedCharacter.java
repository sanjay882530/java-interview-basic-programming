package com.example.java8;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/*Given a String, find the first non-repeated character in it using Stream functions*/
public class FindFirstNonRepetedCharacter {
	
	public static void main(String[] args) {
		String input = "Java articles are Awesome";
		Character firstNonRepeated = input.chars()
                .mapToObj(c -> (char) c)
                .filter(ch -> input.indexOf(ch) == input.lastIndexOf(ch))
                .findFirst()
                .orElse(null);
		System.out.println("First non-repeated character: " + firstNonRepeated);
		 
		List<Character> list = input.chars()
        .mapToObj(c -> (char) c)
        .filter(ch -> input.indexOf(ch) == input.lastIndexOf(ch))
        .toList();
		System.out.println(list);

        
        /*Given a String, find the first repeated character in it using Stream functions*/
        String orElse = Arrays.stream(input.split(""))
        .collect(Collectors.groupingBy(
                Function.identity(),
                LinkedHashMap::new,
                Collectors.counting()))
        .entrySet()
        .stream()
        .filter(e -> e.getValue() != 1)
        .map(Map.Entry::getKey)
        .findFirst().orElse(null);
        
        System.out.println(orElse);
        
       List<Integer> numList= List.of(88,44,55,33,22,33,22,33);
       numList.stream()
        .collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()))
        .entrySet().stream().filter(x-> x.getValue()!=1).map(Map.Entry::getKey).findFirst().ifPresent(System.out::println);
       
	}

}
