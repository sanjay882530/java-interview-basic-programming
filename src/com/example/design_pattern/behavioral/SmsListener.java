package com.example.design_pattern.behavioral;

public class SmsListener implements PaymentListener {

	@Override
	public void onPaymentSuccess(String paymentId) {

		System.out.println("Sms Notify with paymentId " + paymentId);

	}

}
