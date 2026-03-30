package com.logicalstatements;

import java.util.Scanner;

public class PrimeNum {
	static boolean isPrime(int n) {
		boolean status=true;
		if(n==0||n==1) {
			return false;
		}
		for(int i=2;i<=n/2;i++) {
			if(n%i==0) {
				status=false;
				break;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		for (int i = 0; i <= num; i++) {
			if (isPrime(i)) {
				System.out.print(i + " ");
			}
		}
		/*if(isPrime(num)) {
			System.out.println("Given Number is a Prime Number");
		}
		else {
			System.out.println("Given Number is a not Prime Number");
		}*/
		sc.close();

	}

}
