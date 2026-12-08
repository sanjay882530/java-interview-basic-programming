package com.example.java;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.stream.Collectors;

public class RemoveDublicateCharacters {

	public static void main(String[] args) {

		String s = "programming";
		String collect = Arrays.stream(s.split("")).distinct().collect(Collectors.joining());

		System.out.println(collect);

		LinkedHashSet<Character> set = new LinkedHashSet<>();
		for (int i = 0; i < s.length(); i++) {
			set.add(s.charAt(i));
		}

		String collect2 = set.stream().map(x -> String.valueOf(x)).collect(Collectors.joining());
		System.out.println(collect2);

	}
}
