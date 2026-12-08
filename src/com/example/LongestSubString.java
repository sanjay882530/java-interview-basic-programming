package com.example;

public class LongestSubString {
	
	 public static String getLongestPal(String s) {
	       
	        int n = s.length();
	        boolean[][] dp = new boolean[n][n];

	        int start = 0, maxLen = 1;

	        // all substrings of length 1 are palindromes
	        for (int i = 0; i < n; ++i)
	        	dp[i][i] = true;

	        // check for substrings of length 2
	        for (int i = 0; i < n - 1; ++i) {
	            if (s.charAt(i) == s.charAt(i + 1)) {
	                dp[i][i + 1] = true;
	              
	                if(maxLen == 1){
	                    start = i;
	                    maxLen = 2;
	                }
	            }
	        }

	        // check for substrings of length 3 and more
	        for (int len = 3; len <= n; ++len) {
	            for (int i = 0; i <= n - len; ++i) {
	                int j = i + len - 1;

	                if (s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1]) {
	                    dp[i][j] = true;
	                    
	                    if(len > maxLen){
	                        start = i;
	                        maxLen = len;
	                    }
	                }
	            }
	        }

	        return s.substring(start, start + maxLen);
	    }

	
	public static void main(String[] args) {
		
		String str="ababcaabaa";
		
		String longestPal = getLongestPal(str);
		System.out.println(longestPal);
	}

}
