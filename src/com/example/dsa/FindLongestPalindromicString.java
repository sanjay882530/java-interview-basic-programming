package com.example.dsa;

import java.util.ArrayList;
import java.util.List;

public class FindLongestPalindromicString {

	public static boolean checkPalindromic(String s, int start, int end) {

		while (start < end) {
			if (s.charAt(start) != s.charAt(end))
				return false;
			start++;
			end--;
		}
		return true;

	}

	public static List<String> getPalindromicList(List<String> slist) {

		List<String> list = new ArrayList<>();

		for (String s : slist) {

			int n = s.length(), maxLen = 1, start = 0;
			
			for (int i = 0; i < n; i++) {
				for (int j = i; j < n; j++) {
					if (checkPalindromic(s, i, j) && (j - i + 1) > maxLen) {
						maxLen = j - i + 1;
						start = i;
					}
				}
			}
			list.add(s.substring(start, start + maxLen));

		}
		return list;
	}

	public static void main(String[] args) {

		List<String> list = List.of("abcbd", "caaaabbaaad", "cbbd");

		List<String> resultList = getPalindromicList(list);
		System.out.println(resultList);

	}

}
