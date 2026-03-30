package com.logicalstatements;

import java.util.Scanner;

public class ArmStrongNum {
	static boolean isArmStrong(int i) {
		boolean status = false;
		int r = 0;
		int sum = 0;
		int temp = i;
		String str = Integer.toString(temp);
		int digit = str.length();
		while (temp != 0) {
			r = temp % 10;
			temp = temp / 10;
			sum = sum + (int) Math.pow(r, digit);
		}
		if (sum == i) {
			status = true;
		}
		return status;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		// int num=sc.nextInt();
		for (int i = 100; i <= 450; i++) {
			if (isArmStrong(i)) {
				System.out.println(i);
			}
		}
		// boolean flag=isArmStrong(num);
		/*
		 * if(flag) { System.out.println("The number is ArmStrong"); } else {
		 * System.out.println("The number is not ArmStrong"); }
		 */
		sc.close();
	}

}
