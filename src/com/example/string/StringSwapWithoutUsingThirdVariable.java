package com.example.string;

import java.util.ArrayList;
import java.util.Collections;

public class StringSwapWithoutUsingThirdVariable {

	public static void main(String[] args) {

		String s = "Hello";
		String str = "Hi";
		System.out.println("Before swap : First string  " + s + " second String is " + str);
		s = s + str;

		str = s.substring(0, s.length() - str.length());

		s = s.substring(str.length());

		System.out.println("First string  " + s + " second String is " + str);
		
		  ArrayList<String> al = new ArrayList<>();

	        al.add("Apple");
	        al.add("Banana");
	        al.add("Apple");

	        Collections.sort(al); // Using Collections 
	        System.out.println(al);
	}

}
