package com.example.dsa.leetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Problem1TwoSum {
	
	
	public static int[] twoSum(int[] arr, int target) {
		
		
		Map<Integer, Integer> map=new HashMap<>();
		
		for(int i=0; i< arr.length; i++) {
			
			int rem=target-arr[i];
			if(map.containsKey(rem)) {
				
				return new int[] {map.get(rem),i};
						
			}
			
			map.put(arr[i], i);
		}
		return new int[] {};
	}
	
	
	public static void main(String[] args) {
		
		
		int[] arr= {2,7,9,13};
		
		int target=11;
		
		int[] result=twoSum(arr, target);
		System.out.println(Arrays.toString(result));
		
	}

}
