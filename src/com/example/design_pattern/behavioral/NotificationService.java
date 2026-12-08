package com.example.design_pattern.behavioral;

public class NotificationService {
	
	private final EmailListener listener;
	private final SmsListener smsListener;
	
	
	
	
	public NotificationService(EmailListener listener, SmsListener smsListener) {
		this.listener = listener;
		this.smsListener = smsListener;
	}




	public void notifyOnPaymentSuccess(String paymentId) {
		
		listener.onPaymentSuccess(paymentId);
		smsListener.onPaymentSuccess(paymentId);
		
	}

}
