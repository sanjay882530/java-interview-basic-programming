package com.example.string;

public class FindSubStringContains {

	public static boolean isSubString(String s, String goal) {
		if (s.length() != goal.length()) {
			return false;
		}
		if (goal.equals(s)) {
			return true;
		}
		return (s + s).contains(goal);

	}

	public static void main(String[] args) {
		String s = "abcde", goal = "cdeab";
		boolean subString = isSubString(s,goal);
		
		System.out.println("Find status: "+ subString);
	}

}
