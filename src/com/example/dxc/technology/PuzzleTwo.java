package com.example.dxc.technology;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;
 
public class PuzzleTwo {

    public static void main(String[] args) {

        List<String> items = Arrays.asList("apple", "banana", "cherry", "date");
 
        Stream<String> stream = items.stream()

                .filter(s -> s.length() > 4)

                .peek(s -> System.out.println("Processing: " + s));
 
        long count = stream.count();
 
        // Intention: print matching items uppercase

        stream.forEach(s -> System.out.println("Uppercase: " + s.toUpperCase()));

    }

}

 