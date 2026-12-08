package com.example.design_pattern.creational;

public class Singleton {
	
	private static Singleton INSTANCE = null;
	
	private Singleton() {
		
	}
	
	public static Singleton getInstance() {
		
		if(INSTANCE==null) {
			INSTANCE=new Singleton();
		}
		
		return INSTANCE;
	}
}
