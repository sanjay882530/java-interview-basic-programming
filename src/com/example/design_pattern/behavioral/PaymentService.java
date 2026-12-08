package com.example.design_pattern.behavioral;

public class PaymentService {
	
	
	
	
	public static void main(String[] args) {
		
		EmailListener emailService=new EmailListener();
		SmsListener smsListener=new SmsListener();
		NotificationService service =new NotificationService(emailService,smsListener);
		
		service.notifyOnPaymentSuccess("pay12345");
		
	}

}
