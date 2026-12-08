package com.example.arrays;

public class ConjucativeCharatersFind {

	public static String findLongestCongugaticeCharaters(String s){

	    int count=1, maxCount=1, pos=0;
	    
	    for(int i=1; i< s.length(); i++){
	        
	            if(s.charAt(i)==s.charAt(i-1)){
	                count++;
	            }else{
	                count=1;
	            }
	            if(count>maxCount){
	                maxCount=count;
	                pos=i-count+1;
	            }
	        
	    }
	    return s.substring(pos, pos+maxCount);
	}
	    
	    public static void main(String[] args) {
	       String s="aabbabbccccdaaaaa";

	        System.out.println(findLongestCongugaticeCharaters(s));
	        
	        
	        
	    }
}
