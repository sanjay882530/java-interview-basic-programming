package com.example.string;

import java.util.Map;
import java.util.stream.Collectors;

public class StringCountVowelAndConsonants {
	
	public static void main(String[] args) {
		
		
		String str="Hi this is vowel and consonates test";
		
		String testString=str.replace(" ", "");
		int vowelCount=0;
		int consonantCount=0;
			for(int i=0;i<testString.length();i++) {
				
				if(testString.charAt(i)=='a'  || testString.charAt(i)=='e'
						||  testString.charAt(i)=='i' || testString.charAt(i)=='o' || testString.charAt(i)=='u' || testString.charAt(i)=='A'  || testString.charAt(i)=='E'
						||  testString.charAt(i)=='I' || testString.charAt(i)=='O' || testString.charAt(i)=='U') {
					
					vowelCount++;
				}else {
					
					consonantCount++;
				}
					
				
				
			}
			System.out.println("Vowel Count= "+ vowelCount+ " consonet count= "+consonantCount);
			
			 Map<Boolean, Long> result = str.chars()
		                .mapToObj(ch -> (char) ch)
		                .filter(Character::isLetter)
		                .collect(Collectors.partitioningBy(
		                        ch -> "aeiouAEIOU".indexOf(ch) != -1,
		                        Collectors.counting()
		                ));
			 	System.out.println(result);
		        System.out.println("Vowels: " + result.get(true));
		        System.out.println("Consonants: " + result.get(false));
			
	}

}
