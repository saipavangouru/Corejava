package com.oops;

import java.util.Scanner;

public class RetailStore {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Total Purchase Amount:");
		double amount=sc.nextDouble();
		System.out.println("Are You a Regular Customer or Premium Customer");
		System.out.println("1.Regular Customer");
		System.out.println("2.Premium Customer");
		System.out.println("Enter Your Choice:");
		int choice=sc.nextInt();
		Discount d=null;
        switch(choice) {
        case 1->d=new RegularCustomer();
        case 2->d=new PremiumCustomer();
        }
        d.discount(amount);
        sc.close();
	}

}
