package com.example.string;

public class ReverseString {

	public static void main(String[] args) {
		
		String str="Hello how are you";
		
		StringBuilder sb=new StringBuilder();
		System.out.println(str);
		sb.append(str).reverse();
		System.out.println(sb.toString());
		
		//without using inbuild function
		
		for(int i=str.length()-1;i>=0;i--) {
			
			System.out.print(str.charAt(i));
		}
		
	}

}
