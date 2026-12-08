package com.example.java8;

import java.util.Comparator;
import java.util.List;

public class SortStringArrayAccordingToLength {
	//Given a list of strings, sort them according to increasing order of their length?
	
	public static void main(String[] args) {
		List<String> strList=List.of("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C","Angular");
		
		strList.stream()
                .sorted(Comparator.naturalOrder())
                .toList().forEach(System.out:: println);
	List<String> listOfString=List.of("Java","Python", "C","C#","Cobol","Ruby","Angular");
		
		listOfString.stream().sorted(Comparator.naturalOrder()).forEach(System.out::println);
		listOfString.stream()
                .sorted(Comparator.naturalOrder())
                .toList().forEach(System.out:: println);
	}

}
