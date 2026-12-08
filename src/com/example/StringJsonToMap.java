package com.example;

public class StringJsonToMap {
	public static void main(String[] args) {
		String str="{\"name\":\"sanjay\",\"phoneNo\":\"67890098\"}";
		String newStr=str.replaceAll("[^a-z0-9A-Z:,]", " ");
		String[] split = newStr.split(",");
		
		for(String s:split) {
			System.out.println(s);
		}
	}

}
