package com.example;

public class SwapStringWithoutUsingThirdVariable {

	public static void main(String[] args) {

		String s1 = "Hi";
		String s2 = "sanjay";
		System.out.println("Before swaping string is: " + s1 + " " + s2);

		s1 = s2 + s1;
		s2 = s1.substring(s2.length(), s1.length());

		s1 = s1.substring(0, s1.length() - s2.length());

		System.out.println("After swaping string is: " + s1 + " " + s2);

	}
}
