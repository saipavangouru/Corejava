package com.oops;

import java.util.Scanner;

public abstract class Payments {
	public abstract void processPayment(double amount);

}
class CreditCardPayment extends Payments{

	@Override
	public void processPayment(double amount) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Credit Card Number:");
		String cn=sc.nextLine();
		System.out.println("Enter Cvv:");
		String cvv=sc.nextLine();
		System.out.println();
		
		System.out.println("-----Processing Credit Card Payment-----");
		System.out.println("Card Number:"+cn);
		System.out.println("Amount:"+amount);
		System.out.println("Payment Successful Via Credit Card\n");
		System.out.println("-----Receipt-----");
		System.out.println("Payment Method : Credit Card");
		System.out.println("Amount Paid :"+amount);
		System.out.println("Status : Success");
		sc.close();
		
	}
	
}
class UPIPayment extends Payments{

	@Override
	public void processPayment(double amount) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter UPI ID:");
		String upiid=sc.nextLine();
		System.out.println("Enter UPI Pin:");
		String upipin=sc.nextLine();
		System.out.println();
		
		System.out.println("-----Processing UPI Payment-----");
		System.out.println("UPI ID:"+upiid);
		System.out.println("Amount:"+amount);
		System.out.println("Payment Successful Via UPI\n");
		System.out.println("-----Receipt-----");
		System.out.println("Payment Method : UPI");
		System.out.println("Amount Paid :"+amount);
		System.out.println("Status : Success");
		sc.close();
		
		
	}
	
}
