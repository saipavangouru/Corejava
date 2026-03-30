package com.oops;

public interface Payment1 {
	public abstract void processpayment(double amount);

}

class CreditCard implements Payment1 {
	String accountNumber;

	CreditCard(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	@Override
	public void processpayment(double amount) {
		System.out.println("Processing CreditCard Payment!!");
		System.out.println("Entered Account Number:" + accountNumber);
		System.out.println("Entered Amount:" + amount);
		System.out.println("Payment Successful via CreditCard");

	}
}

class DebitCard implements Payment1 {
	String CardNumber;

	DebitCard(String CardNumber) {
		this.CardNumber = CardNumber;
	}

	@Override
	public void processpayment(double amount) {
		System.out.println("Processing DebitCard Payment!!");
		System.out.println("Entered Card Number:" + CardNumber);
		System.out.println("Entered Amount:" + amount);
		System.out.println("Payment Successful via DebitCard");

	}

}

class UPI implements Payment1 {
	String UpiPin;

	UPI(String UpiPin) {
		this.UpiPin = UpiPin;
	}

	@Override
	public void processpayment(double amount) {
		System.out.println("Processing DebitCard Payment!!");
		System.out.println("Entered UPI PIN:" + UpiPin);
		System.out.println("Entered Amount:" + amount);
		System.out.println("Payment Successful via UPI");

	}

}
