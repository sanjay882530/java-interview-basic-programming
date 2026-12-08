package com.example;

public class GenerateFibonacciSeries {

    public static void generateFibonacciSeries(int first, int second, int count) {
        if (count < 0) {
            throw new IllegalArgumentException("count must be non-negative");
        }

        int a = first;
        int b = second;

        for (int i = 0; i < count; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
    }

    public static void main(String[] args) {
        int first = 0;
        int second = 1;
        int count = 15; 
 
        generateFibonacciSeries(first, second, count);
    }
}