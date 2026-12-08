package com.example.oneshort;

public class PallindromString {
	
	public static boolean checkPallindrom(String s) {
		int start=0;
		int end=s.length()-1;
		while(start<end) {
			if(s.charAt(start)!=s.charAt(end)) {
				return false;
			}
			start++;
			end--;
		}
		
		return true;
	}
	
	
	public static void main(String[] args) {
		String str="aba";
		
		if(checkPallindrom(str)) {
			System.out.println("Given string is pallindrom..");
		}else
			System.out.println("Given string is not a pallindrom..");
	}

}
