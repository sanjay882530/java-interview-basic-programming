package com.example;

public class RemoveSpacesInString {

	public static void main(String[] args) {

		String str = " Oops _stands _for _Object _Oriented _Programs  .";
		// first and recamanded

		String replaceStr = str.replace(" ", "");

		System.out.println(replaceStr);

		// second process

		char[] charArray = str.toCharArray();

		StringBuilder sb = new StringBuilder();

		for (char ch : charArray) {

			if (!Character.isWhitespace(ch)) {
				sb.append(ch);
			}
		}
		System.out.println(sb);

	}
}
