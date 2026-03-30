package com.stringhandling;

import java.util.Scanner;

public class Equals {

	public static void main(String[] args) {
		System.out.println("Welcome to Vcube Login Page");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Username:");
		String uname=sc.next();
		System.out.println("Enter Password:");
		String password=sc.next();
		if(uname.equalsIgnoreCase("admin")&&(password.equals("Admin12345"))) {
			System.out.println("welcome to HomePage "+uname);
		}
		else {
			System.err.println("Invalid User Credentials");
		}
		sc.close();
		

	}

}
