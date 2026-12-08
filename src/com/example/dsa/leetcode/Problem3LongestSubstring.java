package com.example.dsa.leetcode;

import java.util.HashSet;
import java.util.Set;

public class Problem3LongestSubstring {

	public static int lengthOfLongestSubstring(String s) {

		int maxLen = 0, start = 0, pos = 0;
		Set<Character> set = new HashSet<>();
		for (int i = 0; i < s.length(); i++) {

			while (set.contains(s.charAt(i))) {

				set.remove(s.charAt(start));
				start++;
			}

			set.add(s.charAt(i));

			int currentPos = i - start + 1;

			if (currentPos > maxLen) {

				maxLen = currentPos;
				pos = start;
			}
		}

		return s.substring(pos, pos + maxLen).length();

	}

	public static void main(String[] args) {
		String s = "abcabcbb";
		int lenCount = lengthOfLongestSubstring(s);

		System.out.println(lenCount);

	}

}
