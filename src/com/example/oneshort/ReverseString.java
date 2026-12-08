package com.example.oneshort;

public class ReverseString {
	
	public static void main(String[] args) {
		String str="Java test";
		
		//first approach 
		for(int i=str.length()-1; i>=0;i--) {
			System.out.print(str.charAt(i));
			
		}
		
		//second approach
		StringBuilder sb=new StringBuilder();
		for(char ch: str.toCharArray()) {
			
			sb.append(ch);
			
		}
		sb.reverse();
		System.out.println(sb.toString());
	}
	
	

}
