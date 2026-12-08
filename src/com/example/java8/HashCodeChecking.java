package com.example.java8;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class HashCodeChecking {

	public static void main(String[] args) {

		HashMap<String, Integer> hashMap = new HashMap<>();

		hashMap.put("mango", 10);
		hashMap.put("banana", 44);
		hashMap.put("apple", 33);
		hashMap.put("lichi", 10);
		hashMap.put("lichi", 100);
		hashMap.put("mango", 10);

		System.out.println(hashMap.hashCode());
		System.out.println(hashMap);

		ConcurrentHashMap<String, Integer> cuncurrent = new ConcurrentHashMap();

		cuncurrent.put("mango", 10);
		cuncurrent.put("banana", 44);
		cuncurrent.put("apple", 33);
		cuncurrent.put("lichi", 10);
		cuncurrent.put("lichi", 100);
		cuncurrent.put("mango", 10);

		System.out.println(cuncurrent.hashCode());
		System.out.println(cuncurrent);
		
		HashMap<String, String> map1 = new HashMap<>();
		map1.put("A", "A");
		map1.put("B", "A");
		map1.put("C", "A");
		System.out.println(map1.hashCode());
		HashMap<String, String> map2 = new HashMap<>();
		map2.put("A", "A");
		map2.put("B", "A");
		map2.put("C", "A");
		System.out.println(map2.hashCode());

	}

}
