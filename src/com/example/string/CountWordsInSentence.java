package com.example.string;

public class CountWordsInSentence {
	
	public static void main(String[] args) {
		
		String str="Comprator is a custom sorting order";
		
		String[] split = str.split(" ");
		System.out.println(split.length);
	}

}
