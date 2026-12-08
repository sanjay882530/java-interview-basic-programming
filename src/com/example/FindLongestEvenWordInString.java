package com.example;

import java.util.Comparator;
import java.util.stream.Stream;

public class FindLongestEvenWordInString {

	public static void main(String[] args) {

		String str = "Java is high level programming language";
		String[] split = str.split(" ");

		/*
		 * ArrayList<String> list = new ArrayList<>(); for (String s : split) {
		 * list.add(s); } System.out.println(list);
		 */
		
		String longWord = Stream.of(split).filter(x-> x.length()%2==0).max(Comparator.comparingInt(String::length)).orElseThrow();
		System.out.println("Longest word::"+longWord);
		//smallest word in string with even no
		String smallestWord = Stream.of(split).filter(x-> x.length()%2==0).min(Comparator.comparingInt(String::length)).orElseThrow();
		System.out.println("smallest word::"+smallestWord);
		
	}

}
