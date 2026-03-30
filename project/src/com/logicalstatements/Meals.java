package com.logicalstatements;

import java.util.Scanner;

public class Meals {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Types Of Meals:->");
		System.out.println("1.Breakfast");
		System.out.println("2.Lunch");
		System.out.println("3.Dinner");
		System.out.println("Choose a Meal:");
		int choice = sc.nextInt();
		System.out.println("Enter Your Budget:");
		int budget = sc.nextInt();
		switch (choice) {
		case 1 -> {
			if (budget < 100) {
				System.out.println("Sorry,not enough budget for this meal");
			} else if (budget > 100 && budget < 200) {
				System.out.println("Basic Meal Selected");
			} else if (budget > 200) {
				System.out.println("Premium Meal Selected");
			}
		}
		case 2 -> {
			if (budget < 100) {
				System.out.println("Sorry,not enough budget for this meal");
			} else if (budget > 100 && budget < 200) {
				System.out.println("Basic Meal Selected");
			} else if (budget > 200) {
				System.out.println("Premium Meal Selected");
			}
		}
		case 3 -> {
			if (budget < 100) {
				System.out.println("Sorry,not enough budget for this meal");
			} else if (budget > 100 && budget < 200) {
				System.out.println("Basic Meal Selected");
			} else if (budget > 200) {
				System.out.println("Premium Meal Selected");
			}
		}
		default -> System.out.println("Invalid Choice");
		}
		sc.close();
	}

}
