package com.logicalstatements;

import java.util.Scanner;

public class MagicNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		int sum=0;
		int r=0;
		while(num!=0) {
			r=num%10;
			sum=sum+r;
			num=num/10;
		}
		int sum1=0;
		int r1=0;
		while(sum!=0) {
			r1=sum%10;
			sum1=sum1+r1;
			sum=sum/10;
		}
		if(sum1==1) {
			System.out.println("Given Number is a Magic Number");
		}
		else {
			System.out.println("Given Number is not a Magic Number");
		}

	}

}
