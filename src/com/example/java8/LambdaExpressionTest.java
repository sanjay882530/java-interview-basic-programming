package com.example.java8;
@FunctionalInterface
 interface TestOne{
	public abstract void m1();
}

public class LambdaExpressionTest {

	
	public static void main(String[] args) {
		TestOne tObj=()-> System.out.println("Functional interface method call");
		tObj.m1();
	}
}
