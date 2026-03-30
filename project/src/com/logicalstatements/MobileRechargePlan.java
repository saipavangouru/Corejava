package com.logicalstatements;

import java.util.Scanner;

public class MobileRechargePlan {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Mobile Number:");
		long mb=sc.nextLong();
		System.out.println("Choose Plan");
		int plancode=sc.nextInt();
		switch(plancode) {
		case 1->System.out.println("199/- 1.5GB/day for 28 days");
		case 2->System.out.println("399/- 2GB/day for 56 days");
		case 3->System.out.println("599/- 3GB/day for 84 days");
		case 4->System.out.println("999/- Unlimited data for 84 days");
		default->System.out.println("Plan Unavailable");
		}
        sc.close();
	}

}
