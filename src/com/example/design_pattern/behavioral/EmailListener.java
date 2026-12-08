package com.example.design_pattern.behavioral;

public class EmailListener implements PaymentListener{

	@Override
	public void onPaymentSuccess(String paymentId) {
		
		System.out.println("Email notify with paymentId "+paymentId);
		
	}

}
