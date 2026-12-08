package com.example.dsa;

public class DynamicProgramming {

	public static int numDecodings(String s) {

		if (s == null || s.length() == 0) {
			return 0;
		}

		int n = s.length();

		int[] dp = new int[n + 1];

		// Empty string has one way to decode
		dp[0] = 1;

		// A string starting with zero cannot be decoded
		dp[1] = s.charAt(0) == '0' ? 0 : 1;

		for (int i = 2; i <= n; i++) {

			// Check single digit
			int oneDigit = s.charAt(i - 1) - '0';

			if (oneDigit >= 1 && oneDigit <= 9) {
				dp[i] += dp[i - 1];
			}

			// Check two digits
			int twoDigit = Integer.parseInt(s.substring(i - 2, i));

			if (twoDigit >= 10 && twoDigit <= 26) {
				dp[i] += dp[i - 2];
			}
		}

		return dp[n];
	}

	public static void main(String[] args) {

		System.out.println(numDecodings("12")); // 2
		System.out.println(numDecodings("226")); // 3
		System.out.println(numDecodings("06")); // 0
		System.out.println(numDecodings("111")); // 3
	}

}
