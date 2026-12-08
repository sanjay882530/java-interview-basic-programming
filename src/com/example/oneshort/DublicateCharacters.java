package com.example.oneshort;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DublicateCharacters {
	 public static void main(String[] args) {

	        String str = "Java is protramming";
	        Map<Character, Integer> map = new LinkedHashMap<>();

	        for (char ch : str.toCharArray()) {
	            if (ch != ' ') {
	                map.put(ch, map.getOrDefault(ch, 0) + 1);
	            }
	        }

	        List<Character> charList = map.entrySet().stream()
	                .filter(e -> e.getValue() > 1)
	                .map(Map.Entry::getKey).toList();

	        
	            System.out.println("Dublicate character::"+charList);
	    }
}
