
package com.example.dsa;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.stream.Collectors;
import java.util.stream.Stream;
class ArrayTest{

public static void main(String[] args){

		int arr[] = {1,2,3,4};
        int arr1[] = {5,8,9,3};
        int arr2[] = {10,11,22,12};
        int arr3[] = {12,43,34,23};

      List<int[]> collect = Stream.of(arr,arr1,arr2,arr3).collect(Collectors.toList());
       collect.stream().forEach(x-> {
    	   Arrays.sort(x);
    	   System.out.println(Arrays.toString(x));
       });
       CompletableFuture<String> future =
    	        CompletableFuture.supplyAsync(() -> "java")
    	                .thenApply(x-> x.concat(" programming")).thenApply(String :: toUpperCase);
    	System.out.println(future.join());
    	
    	
    	
}
}