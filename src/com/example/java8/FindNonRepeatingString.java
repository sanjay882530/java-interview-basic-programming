package com.example.java8;

import java.util.HashSet;
import java.util.Set;

public class FindNonRepeatingString {
    
    public static int lengthOfLongestSubString(String s) {
        Set<Character> set = new HashSet<>();
        int maxLength = 0;
        int left = 0;

        for (int right = 0; right < s.length(); right++) {
            char currentChar = s.charAt(right);

            while (set.contains(currentChar)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(currentChar);

            maxLength = Math.max(maxLength, right - left + 1);
        }
        
        return maxLength;
    }
    
    public static void main(String[] args) {
        String testStr = "CollCollCollection";
        int result = lengthOfLongestSubString(testStr);
        
        // Outputs: Longest substring length for abcabcbb is: 3 ("abc")
        System.out.println("Longest substring length for " + testStr + " is: " + result);
    }
}
