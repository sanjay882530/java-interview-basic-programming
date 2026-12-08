package com.example.string;

public class FindLongestConjugeative {

	public static void main(String[] args) {

		String str = "aabbcccddddaaaaa";

		System.out.println(findLongestConjugeative(str));
	}

	private static String findLongestConjugeative(String str) {

		int maxCount = 1, count = 1, pos = 0;

		for (int i = 1; i < str.length(); i++) {

			if (str.charAt(i - 1) == str.charAt(i)) 
				count++;
		  else 
				count = 1;

			if (count > maxCount) {
				maxCount = count;
				pos = i - count + 1;

			}
		}

		return str.substring(pos, pos + maxCount);
	}
}
