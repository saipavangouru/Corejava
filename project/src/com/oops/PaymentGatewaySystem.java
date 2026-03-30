package com.oops;

import java.util.Scanner;

public class PaymentGatewaySystem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Payment Amount:");
		double amount=sc.nextDouble();
		System.out.println("Choose Payment Method:");
		System.out.println("1.Credit Card");
		System.out.println("2.UPI");
		System.out.println("Enter Your Choice:");
		int choice=sc.nextInt();
		Payments p=null;
		switch(choice) {
		case 1-> p=new CreditCardPayment();
		case 2-> p=new UPIPayment();
		default->System.out.println("Invalid Choice");
		}
		p.processPayment(amount);
		sc.close();

	}

}
