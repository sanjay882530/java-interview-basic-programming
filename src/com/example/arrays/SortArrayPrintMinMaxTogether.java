package com.example.arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class SortArrayPrintMinMaxTogether {

    public static void main(String[] args) {

        int arr[] = {1, 6, 19, 12, 45, 9, 34, 8};

        Arrays.sort(arr);

        System.out.println("Sorted Array: " + Arrays.toString(arr));

        ArrayList<Integer> list = new ArrayList<>();

        int min = 0;
        int max = arr.length - 1;

        while (min <= max) {

            // First minimum
            list.add(arr[min]);

            // Then maximum
            if (min != max) {
                list.add(arr[max]);
            }

            min++;
            max--;
        }

        System.out.println("Min-Max Array: " + list);
    }
}
