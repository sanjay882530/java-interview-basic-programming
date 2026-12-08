package com.example.design_pattern.creational;

public class Stripe implements Payment{

	@Override
	public void pay(double amount) {
		
		System.out.print(amount +" Strip pay Amount paid successfully");
		
	}

	
	
}
