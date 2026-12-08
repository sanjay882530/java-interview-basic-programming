package com.example.java8;

import java.util.Map;
import java.util.Map.Entry;

public class FindTopperStudent {
	
	public static void main(String[] args) {
		
		Map<String, Integer> student = Map.of("Khushi",490, "sanjay",300, "deepak",400, "Ankit", 450);
		Entry<String, Integer> orElseThrow = student.entrySet().stream().max(Map.Entry.comparingByValue()).orElseThrow();
		System.out.println(orElseThrow);
	}

}
