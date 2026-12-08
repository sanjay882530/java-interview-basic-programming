package com.example.oneshort;

import java.util.LinkedHashMap;
import java.util.Map;

public class FirstNonRepeatingChar {

    public static void main(String[] args) {

        String str = "Sanjay Verma";
        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray()) {
            if (ch != ' ') {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        Character nonRepeatChar = map.entrySet().stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);

        if (nonRepeatChar != null) {
            System.out.println("Non repeating character is: " + nonRepeatChar);
        } else {
            System.out.println("No non repeating character found.");
        }
    }
}