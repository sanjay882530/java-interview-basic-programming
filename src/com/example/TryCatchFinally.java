package com.example;

import java.util.concurrent.Executors;

public class TryCatchFinally {
	
	
	
	public static void main(String[] args) {
		
		try {
			System.out.println("Try block executed");
			System.out.println(10/0);
			
		}catch(Exception e) {
			
			System.out.println("catch block executed");
			System.exit(0);
		}finally {
			
			System.out.println("Finally block executed");
		}
		
		Executors.newFixedThreadPool(3);
		
		
	}

}
