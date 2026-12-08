package com.example.design_pattern.creational;

public class CheckFactoryPattern {
	
	public static void main(String[] args) {
		
		
		
		
		Payment payment = PaymentFactory.create("paypal");
		payment.pay(399);
	}

}
