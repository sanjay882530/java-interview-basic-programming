
package com.example;

public class FindLongestPalindromicSubstring {

	public static String getLongestPalindromic(String s) {

		if (s == null || s.length() == 0) {
			return "";
		}

		int start = 0;
		int maxLen = 0;

		for (int i = 0; i < s.length(); i++) {

			// Odd length palindrome
			int len1 = expandAroundCenter(s, i, i);

			// Even length palindrome
			int len2 = expandAroundCenter(s, i, i + 1);

			int currentLen = Math.max(len1, len2);

			if (currentLen > maxLen) {

				maxLen = currentLen;

				start = i - (currentLen - 1) / 2;
			}
		}

		return s.substring(start, start + maxLen);
	}

	public static int expandAroundCenter(String s, int left, int right) {

		while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {

			left--;
			right++;
		}

		return right - left - 1;
	}

	public static void main(String[] args) {

		String s = "babacaabbaa";

		String result = getLongestPalindromic(s);

		System.out.println(result);
	}
}
