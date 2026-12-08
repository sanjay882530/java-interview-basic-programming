package com.example;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFrequency {

	public static void main(String[] args) {

		// Number frequency count
		int arr[]= {6,4,5,6,4,3,6,7,9,12,23,4,5,22,34,23};
		
		Map<Integer, Integer> result=new TreeMap<>();
		for(int num:arr) {
			
			result.put(num, result.getOrDefault(num, 0)+1);
		}
		System.out.println(result);
		
		
		List<Integer> list = result.entrySet().stream().map(x-> x.getKey()).toList();
		System.out.println(list);
		
		//String frequency count
		String[] str= {"sanjay","sumit","aditi","aaradhya","sanjay","aditi"};
		
		Map<String,Integer> strResult=new TreeMap<>();
		
		for(String s:str) {
			strResult.put(s, strResult.getOrDefault(s, 0)+1);
		}
		System.out.println(strResult);
		
		
		//Character frequency count
		
		String strLine="Comparable interface have only one method for compareTo";
		
		
		Map<Character, Long> collect = strLine.chars().mapToObj(ch-> (char) ch).filter(x-> x!=' ')
		.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));
		
		System.out.println(collect);
	}

}
