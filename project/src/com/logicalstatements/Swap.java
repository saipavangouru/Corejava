package com.logicalstatements;

public class Swap {

	public static void main(String[] args) {
		int a=3;
		int b=5;
		int temp=0;
		
		temp=a;
		a=b;
		b=temp;
		
		System.out.println("a="+a);
		System.out.println("b="+b);
		
		int a1=4;
		int b1=6;
		a1=a1+b1;
		b1=a1-b1;
		a1=a1-b1;
		
		System.out.println("a1="+a1);
		System.out.println("b1="+b1);


	}

}
