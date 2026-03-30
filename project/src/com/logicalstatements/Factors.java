package com.logicalstatements;

import java.util.Scanner;

public class Factors {
	static void factors(int n) {
		for (int i = 1; i <= n / 2; i++) {
			if (n % i == 0) {
				System.out.print(i+" ");
			}
		}
		System.out.println(n);

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number:");
		int num = sc.nextInt();
		System.out.println("Factors of" + num + "is:");
		factors(num);
		sc.close();
	}

}
