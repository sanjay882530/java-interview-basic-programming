package com.example.design_pattern.behavioral;
interface Listner {
	public void onPayment(double amount);
}

class SmsListner implements Listner {

	@Override
	public void onPayment(double amount) {
		System.out.println("Sms payment successfully"+ amount);
	}
	
}

class EmailListner implements Listner{

	@Override
	public void onPayment(double amount) {
		System.out.println("Email payment successfully"+ amount);
		
	}
	
}

class Notifier {
	private final SmsListner sms;
	private final EmailListner email;
	public Notifier(SmsListner sms, EmailListner email) {
		this.sms = sms;
		this.email = email;
	}
	
	public void notify(double amount) {
		sms.onPayment(amount);
		email.onPayment(amount);
		
	}
}


public class ObserverTest {
	
	public static void main(String[] args) {
		SmsListner sms = new SmsListner();
		EmailListner email = new EmailListner();
		Notifier notify = new Notifier(sms, email);
		
		notify.notify(499.00);
	}
	
	
}
