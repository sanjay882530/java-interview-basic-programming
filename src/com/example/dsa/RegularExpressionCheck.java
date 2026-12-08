package com.example.dsa;

public class RegularExpressionCheck {

	public static void main(String[] args) throws java.lang.Exception {
		// your code goes here
		System.out.println(isMatch("aa", "a*"));
		
	}

	public static boolean isMatch(String s, String p) {
		return s.matches(p);
	}

}
