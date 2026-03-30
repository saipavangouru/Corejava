package com.oops;

import java.util.Scanner;

abstract class Payment {
	protected double amount;

	public Payment(double amount) {
		this.amount = amount;
	}

	public abstract void processpayment();

}

class Creditcard extends Payment {
	public Creditcard(double amount) {
		super(amount);
	}

	@Override
	public void processpayment() {
		double transactionAmount = amount * 0.02;
		double total = amount + transactionAmount;
		System.out.println("Payment Method:Credit Card");
		System.out.println("Amount:" + amount);
		System.out.println("Transaction Fee:" + transactionAmount);
		System.out.println("Total Amount:" + total);
	}
}

class Paypal extends Payment {
	public Paypal(double amount) {
		super(amount);
	}

	@Override
	public void processpayment() {
		double transactionAmount = amount * 0.03 + 10;
		double total = amount + transactionAmount;
		System.out.println("Payment Method:PayPal");
		System.out.println("Amount:" + amount);
		System.out.println("Transaction Fee:" + transactionAmount);
		System.out.println("Total Amount:" + total);
	}
}

class Upi extends Payment {
	public Upi(double amount) {
		super(amount);
	}

	@Override
	public void processpayment() {
		double transactionAmount = 5;
		double total = amount + transactionAmount;
		System.out.println("Payment Method:UPI");
		System.out.println("Amount:" + amount);
		System.out.println("Transaction Fee:" + transactionAmount);
		System.out.println("Total Amount:" + total);
	}
}

public class EcommercePaymentSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("-----E-Commerce Payment System-----");
		System.out.println("Enter amount:");
		double amount = sc.nextDouble();
		System.out.println("Select Payment Options:");
		System.out.println("1.Credit Card");
		System.out.println("2.PayPal");
		System.out.println("3.UPI");
		int choice = sc.nextInt();
		Payment payment = null;
		switch (choice) {
		case 1 -> {
			payment = new Creditcard(amount);
		}
		case 2 -> {
			payment = new Paypal(amount);
		}
		case 3 -> {
			payment = new Upi(amount);
		}
		default -> {
			System.out.println("Invalid Choice");
			//System.exit(0);
		}
		}
		System.out.println("-----Payment Summary-----");
		payment.processpayment();
		sc.close();

	}

}
