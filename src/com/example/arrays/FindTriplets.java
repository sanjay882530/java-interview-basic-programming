package com.example.arrays;

import java.util.*;

public class FindTriplets {

    public static void main(String[] args) {

        int[] arr = {3, 16, 16, 7, 9, 16, 12, 16, 6, 9};

        Set<Integer> set = new HashSet<>();

        for (int num : arr) {
            set.add(num);
        }

        Set<String> triplets = new LinkedHashSet<>();

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                int sum = arr[i] + arr[j];

                if (set.contains(sum)) {

                    int a = Math.min(arr[i], arr[j]);
                    int b = Math.max(arr[i], arr[j]);

                    triplets.add(a + " + " + b + " = " + sum);
                }
            }
        }

        triplets.forEach(System.out::println);

        System.out.println("Total triplets: " + triplets.size());
        
        System.out.println(Math.max(6, 4));
    }
}
