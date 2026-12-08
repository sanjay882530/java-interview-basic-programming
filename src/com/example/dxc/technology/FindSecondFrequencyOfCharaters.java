package com.example.dxc.technology;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindSecondFrequencyOfCharaters {
	
	
	public static void main(String[] args) {
		
		
		String str="Sanjay Prasad Verma";
		
		//First approach
		  List<Entry<String, Long>> list = Arrays.stream(str.toLowerCase().split("")).filter(x-> !x.isBlank())
		.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,  Collectors.counting()))
		.entrySet().stream().filter(x-> x.getValue()>1).skip(1).limit(1).toList();
		
		System.out.println(list);
		
		//second approach 
		
		 Map<Character, Integer> map=new LinkedHashMap<>();
		  
		  	String s=str.replace(" ", "").toLowerCase();
		  for(int i=0; i<s.length(); i++) {
			  
			  map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
		  }
		  
		  System.out.println(map);
		  
		  Character character = map.entrySet().stream().filter(x-> x.getValue()>1).map(x-> x.getKey()).skip(1).findFirst().get();
		
		System.out.println(character);
		
	}

}
