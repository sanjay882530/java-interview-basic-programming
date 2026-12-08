package com.example;

public class TryCatchTest {

	public static void main(String[] args) {

		System.out.println(m1());
		
	}
	
	static int m1()
	{
		
		try {
			System.out.println("In outer try");
			try {
				System.out.println("In inner try");
				
				int num=16;
				num%=2;
				System.out.println(num);
			}catch(NullPointerException e) {
				System.out.println("In inner catch");
			}finally{
				System.out.println("In inner finally");
				return 10;
			}
		}catch(NullPointerException e) {
			System.out.println("In outer try");
		}finally{
			System.out.println("In outer finally");
		}
		System.out.println("After outer try/catch/finally");
		return 30;
	}
	
}
