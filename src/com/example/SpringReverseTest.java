package com.example;

/*
 * Input:=Sanjay{developer} java
 * Output=Sanjay{repoleved} java

 */
public class SpringReverseTest {
	public static void main(String[] args) {
		String str = "Sanjay{developer} java";
		// approch first
		int start = 0;
		int end = 0;
		for (int i = 0; i < str.length() - 1; i++) {
			char charAt = str.charAt(i);
			if (charAt == '{') {
				start = i;
			}
			if (charAt == '}') {
				end = i;
			}
		}
		StringBuffer sub = new StringBuffer();
		sub.append(str.substring(start + 1, end));
		sub.reverse();
		System.out.println(str);
		String newReplaced = str.replace(str.substring(start + 1, end), sub);
		System.out.println(newReplaced);

		// approch second
		String str1 = "Sanjay{developer} java";
		StringBuffer sub1 = new StringBuffer();
		int s = str1.indexOf("{");
		int e = str1.indexOf("}");
		sub1.append(str1.substring(s + 1, e));
		sub1.reverse();
		String newString = str1.replace(str1.substring(s + 1, e), sub1);
		System.out.println(newString);

	}
}
