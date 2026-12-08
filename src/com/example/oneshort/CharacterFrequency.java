package com.example.oneshort;

import java.util.LinkedHashMap;
import java.util.Map;

public class CharacterFrequency {
	public static void main(String[] args) {

		String str = "Java is protramming";
		Map<Character, Integer> map = new LinkedHashMap<>();

		for (char ch : str.toCharArray()) {
			if (ch != ' ') {
				map.put(ch, map.getOrDefault(ch, 0) + 1);
			}
		}

		System.out.println("Dublicate character::" + map);
	}
}
