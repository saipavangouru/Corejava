package com.logicalstatements;

import java.util.Scanner;

public class PerfectNum {
	static boolean isPerfectnum(int n) {
		boolean status=false;
		int sum=0;
		for(int i=1;i<n;i++) {
			if(n%i==0) {
				sum=sum+i;
			}
		}
		if(sum==n) {
			status=true;
		}
		return status;
		
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		boolean flag=isPerfectnum(num);
		if(flag) {
			System.out.println("The Given Number is Perfect");
		}
		else {
			System.out.println("The Given Number is not Perfect");
		}
		sc.close();

	}

}
