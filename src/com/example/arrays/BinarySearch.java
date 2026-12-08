
package com.example.arrays;

import java.util.Arrays;

public class BinarySearch {

    public static boolean searchElement(int[] arr, int target) {

        // Step 1: Sort the array using Bubble Sort
        for (int i = 0; i < arr.length - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swapped = true;
                }
            }

            if (!swapped) {
                break;
            }
        }

        System.out.println("Sorted Array: " + Arrays.toString(arr));

        // Step 2: Binary Search
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            System.out.println("Checking index: " + mid);

            if (arr[mid] == target) {
                return true;
            }
            else if (arr[mid] > target) {
                end = mid - 1;
            }
            else {
                start = mid + 1;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int[] arr = {23, 33, 5, 22, 9, 25, 14};

        int target = 33;

        boolean status = searchElement(arr, target);

        if (status) {
            System.out.println("Target element is found.");
        }
        else {
            System.out.println("Target element is not found.");
        }
    }
}
