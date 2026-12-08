package com.example.java8;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortAlphanumbericList {
	
	public static void main(String[] args) {
	List<String> list=List.of("H3i", "he2llo", "ho1w", "whe4re");
	List<String> sortedList = list.stream()
            .sorted(Comparator.comparingInt(
                    x -> Integer.parseInt(x.replaceAll("[a-zA-Z]", ""))
            ))
            .toList();
	
	System.out.println(sortedList);
	List<String> sortByNo=new ArrayList<>();
	
	/*
	 * List<String> list1=list.stream().map(x-> x.replaceAll("[a-zA-Z]", ""))
	 * .sorted(Comparator.naturalOrder()).toList(); for(String i: list1) {
	 * for(String s: list) { if(s.contains(i)) { sortByNo.add(s) ; } }
	 * 
	 * } System.out.println(sortByNo);
	 */
	
	}

}
