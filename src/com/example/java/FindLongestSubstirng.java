package com.example.java;

import java.util.HashSet;
import java.util.Set;

public class FindLongestSubstirng {

	public static String getLongestSubstring(String s) {

		Set<Character> set = new HashSet<>();
		int left = 0;
		int maxLen = 0;
		int startIndex = 0;

		for (int right = 0; right < s.length(); right++) {

			while (set.contains(s.charAt(right))) {

				set.remove(s.charAt(left));
				left++;
			}

			set.add(s.charAt(right));

			if ((right - left + 1 > maxLen)) {
				maxLen = right - left + 1;
				startIndex = left;

			}

		}

		return s.substring(startIndex, startIndex + maxLen);

	}

	public static void main(String[] args) {

		String s = "aabccdca";

		System.out.println("Get Longest subString is.. " + getLongestSubstring(s));

	}

}
