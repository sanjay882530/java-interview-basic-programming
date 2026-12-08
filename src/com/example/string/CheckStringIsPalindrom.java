package com.example.string;

public class CheckStringIsPalindrom {
	
	public static void main(String[] args) {
		
		String str="Madam";
		String normal=str.toLowerCase();
		StringBuffer sb=new StringBuffer(normal).reverse();
		
		if(sb.toString().equals(normal)) {
			
			System.out.println("String is palindrom no");
		}else {
			System.out.println("String is not a palindrom");
		}
		 
	}

}
