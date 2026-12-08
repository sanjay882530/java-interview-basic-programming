package com.example.design_pattern.creational;

public class PaymentFactory {
	
	
	public static Payment create(String type) {
		
		switch(type.toUpperCase()) {
		case "STRIPE"-> {
			 Payment pay= new Stripe();
			 return pay;
		}
		case "PAYPAL" -> {
			Payment pay=new Paypal();
			 return pay;
		}
		default -> new RuntimeException("payment method not found");
		}
		return null;
	}

}
