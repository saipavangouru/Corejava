package com.logicalstatements;

import java.util.Scanner;

public class Age {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age:");
		int age = sc.nextInt();
		if (age > 0 && age <= 5) {
			System.out.println("You are a Kid");
		} else if (age > 5 && age <= 12) {
			System.out.println("You are a child");
		} else if (age > 12 && age <= 19) {
			System.out.println("You are teen");
		} else if (age > 19 && age <= 35) {
			System.out.println("You are young");
		} else if (age > 35 && age <= 60) {
			System.out.println("You are middle age");
		} else {
			System.out.println("You are Old age");
		}
		sc.close();

	}

}
