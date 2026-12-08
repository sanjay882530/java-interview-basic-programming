package com.example.dsa;

public class Test {

	public static boolean checkPalindromicString(String s, int start, int end) {

		while (start > end) {
			if (start != end)
				return false;

			start++;
			end--;
		}

		return true;
	}

	public static String getLongestSubString(String s) {
		
		int maxLen=0, start=0;
		
		for(int i=0; i< s.length(); i++) {
			
			for(int j=i; j<s.length(); j++) {
				
				if( checkPalindromicString(s,i,j) && (j-i+1)> maxLen) {
					
					maxLen=j-i+1;
					start=i;
				}
				
			}
		}
		return s.substring(start, maxLen+start);
	}

	public static void main(String[] args) {

		String s = "programming";
		
		String longestSubString = getLongestSubString(s);
		
		System.out.println(longestSubString);

	}

}
