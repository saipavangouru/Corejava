package com.oops;

import java.util.Scanner;

public class ECommercePayment {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("E-Commerce Payment system");
		System.out.println("Enter amount:");
		double amount = sc.nextDouble();
		if (amount <= 0) {
			System.out.println("Invalid Amount! Payment Failed");
		}
		System.out.println("Select Payment Options");
		System.out.println("1.CreditCard");
		System.out.println("2.DebitCard");
		System.out.println("3.UPI");
		System.out.println("Enter Your Choice:");
		int choice = sc.nextInt();
		Payment1 p = null;
		switch (choice) {
		case 1 -> {
			System.out.println("Enter Account Number:");
			String accono=sc.next();
			p = new CreditCard(accono);
		}
		case 2 -> {
			System.out.println("Enter Card Number:");
			String cardno=sc.next();
			p = new DebitCard(cardno);
		}
		case 3 -> {
			System.out.println("Enter UPI PIN:");
			String upipin=sc.next();
			p = new UPI(upipin);
		}
		default -> {
			System.out.println("Invalid Choice! ");
		}
		}
		p.processpayment(amount);
		sc.close();
	}

}
