package com.example.design_pattern.creational;

public class Paypal implements Payment{

	@Override
	public void pay(double amount) {
		
		System.out.print(amount +" Paypal pay Amount paid successfully");
		
	}

}
