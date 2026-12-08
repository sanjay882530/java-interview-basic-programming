package com.example.oneshort;

import java.util.LinkedHashMap;
import java.util.Map;

 class TestLRUCache<K,V> extends LinkedHashMap<K, V>{
	
 private final int capacity;
 
 	public TestLRUCache(int capacity) {
 		super(capacity, 0.75f, true);
 		this.capacity=capacity;
 		
 	}
	
 	 
     protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
         return size() > capacity;
     }
	

}
 
 public class LRUCache{
	public static void main(String[] args) {
		TestLRUCache<String, Integer> value= new TestLRUCache(2);
		
		value.put("Sanjay", 45);
		value.put("Manish", 43);
		System.out.print(value.get("Sanjay"));
		
		value.put("Rahul", 67);
		value.put("deepak", 45);
		System.out.print(value.get("deepak"));
		value.put("sanjay", 67);
		//value.put("jyoti", 45);
		
		System.out.println(value);
	} 
 }
