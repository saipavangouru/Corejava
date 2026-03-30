package com.logicalstatements;

import java.util.Scanner;

public class FibRec {
	static int printFib(int n) {
		if(n<=1) {
			return n;
		}
		else {
			return printFib(n-1)+printFib(n-2);
		}
	}
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		for(int i=0;i<=num;i++) {
		System.out.print(printFib(i)+" ");
		}
		sc.close();
	}

}
