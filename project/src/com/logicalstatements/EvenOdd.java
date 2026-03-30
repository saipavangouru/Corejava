package com.logicalstatements;

public class EvenOdd {

	public static void main(String[] args) {
		System.out.println("Even Numbers:");
		for(int i=100;i<=200;i++) {
			if(i%2==0) {
				System.out.print(i+" ");
			}
			
		}
		System.out.println();
		System.out.println("Odd Numbers:");
		for(int i=100;i<=200;i++) {
			if(i%2==1) {
				System.out.print(i+" ");
			}
	    }
	}

}
