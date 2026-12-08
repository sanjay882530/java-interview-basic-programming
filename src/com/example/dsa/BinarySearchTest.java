package com.example.dsa;

public class BinarySearchTest {

    static void searchArray(int[] arr) {

        int start = 0;
        int end = arr.length - 1;
        int searchElement = 6;

        while (start <= end) {

            int mid = (start + end) / 2;

            if (arr[mid] == searchElement) {
                System.out.println("Search element is present at index = "
                        + mid + ", value = " + arr[mid]);
                break;
            } else if (arr[mid] < searchElement) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};

        searchArray(arr);
    }
}