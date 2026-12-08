package com.example.oneshort;

import java.util.Arrays;

public class RotateArray {

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5};

        int k = 2;
        int n = arr.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Left Rotation
        for (int i = 0; i < n; i++) {
            left[i] = arr[(i + k) % n];
        }

        System.out.println("Left Rotation: " + Arrays.toString(left));

        // Right Rotation
        for (int i = 0; i < n; i++) {
            right[(i + k) % n] = arr[i];
        }

        System.out.println("Right Rotation: " + Arrays.toString(right));
    }
}