
package com.example;
import java.util.ArrayList;
import java.util.Collections;

public class ArraySummation {

    public static void main(String[] args) {

        int arr[] = {2, 4, 3};
        int arr2[] = {5, 6, 4};

        ArrayList<Integer> result = new ArrayList<>();

        int carry = 0;

        for (int i = arr.length - 1; i >= 0; i--) {

            int sum = arr[i] + arr2[i] + carry;

            result.add(sum % 10);
           // System.out.println("sum"+sum +" sum mode"+sum % 10);
            carry = sum / 10;
        }

        if (carry > 0) {
            result.add(carry);
        }

        Collections.reverse(result);

        System.out.println(result);
        
        
    }
}