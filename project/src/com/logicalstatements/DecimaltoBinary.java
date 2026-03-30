package com.logicalstatements;

import java.util.Scanner;

public class DecimaltoBinary {
	static String dectobin(int n) {
		int r=0;
		String binarynum="";
		while(n!=0) {
			r=n%2;
			n=n/2;
			binarynum=r+binarynum;
		}
		return binarynum;
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		String binarynum=dectobin(num);
		System.out.println("Binary Number:"+binarynum);
		sc.close();
	}

}
