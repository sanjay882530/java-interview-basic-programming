package com.example;
@FunctionalInterface
interface MyInterface{
	int m1(int num);
	
	default void m2() {
		System.out.println("Default method call");
		mul();
	}
	
	static void sum(int num, int num1) {
		System.out.println(num+num1);
	}
	private static void mul() {
		System.out.println(10*89);
	}
}
public class FunctionalInterfaceTest {
	
	public static void main(String[] args) {
		MyInterface m=(x)-> 
		{
			System.out.println("Value of "+x);
			return x;
		};
		
		m.m1(20);
		
		m.m2();
		//m.mul();
		MyInterface.sum(10,10);
	}

}
