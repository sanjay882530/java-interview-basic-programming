package com.example.java;

import java.util.Arrays;
import java.util.stream.Collectors;

public class AnagramTest {

	public static boolean isAnagram(String s1, String s2) {

		if (s1.length() != s2.length())
			return false;

		String collect = Arrays.stream(s1.split("")).sorted().collect(Collectors.joining());
		String collect1 = Arrays.stream(s2.split("")).sorted().collect(Collectors.joining());
		if (collect.equals(collect1))
			return true;
		else
			return false;
	}

	public static void main(String[] args) {

		String s = "listen";
		String str = "silent";

		if (isAnagram(s, str))
			System.out.println("Stirng is anagram");
		else
			System.out.println("Stirng is not anagram");

	}

}
