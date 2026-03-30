package com.logicalstatements;

import java.util.Scanner;

public class Fibonacci {
	static void printFibonacci(int n) {
		int a=0;
		int b=1;
		int c=0;
		System.out.print(a+" "+b);
		for(int i=1;i<=n-2;i++) {
			c=a+b;
			System.out.print(" "+c);
			a=b;
			b=c;
		}		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		printFibonacci(num);
		
		sc.close();

	}

}
