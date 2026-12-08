package com.example;

public class CheckStringIsPalindrome {
	
	
	public static boolean isPalindrome(String s) {
		
		int left=0;
		int right=s.length()-1;
		boolean result=true;
		while(left<right) {
			if(s.charAt(left)!=s.charAt(right)) {
				result=false;
				break;
			}
			
			left++;
			right--;
		}
		return result;
	}
	
	public static boolean checkStringIsPalindrome(String s) {
		
		StringBuilder sb=new StringBuilder().append(s).reverse();
		System.out.println("Given string : "+s +" Reverse string : "+sb);
		if(s.equals(sb.toString())){
			return true;
		}
		
		return false;
	}
	
	public static void main(String[] args) {

	    boolean palindrome = isPalindrome("madam");
	    
	    boolean palindrome1= checkStringIsPalindrome("racar");

	    if (palindrome1) {
	        System.out.println("Palindrome");
	    } else {
	        System.out.println("Not Palindrome");
	    }

	    
	}

}
