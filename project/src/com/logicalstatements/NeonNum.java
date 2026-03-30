package com.logicalstatements;

import java.util.Scanner;

public class NeonNum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
        int a = num * num;
		int temp = a;
		int sum = 0;
		while (temp > 0) {
			int n = temp % 10;
			sum = sum + n;
			temp = temp / 10;
		}
		if (sum == num) {
			System.out.println("It is neon number");
		}
		sc.close();
	}

}
