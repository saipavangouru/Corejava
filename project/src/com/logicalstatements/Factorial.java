package com.logicalstatements;

import java.util.Scanner;

public class Factorial {
	static long findFact(int n) {
		if(n==0||n==1){
			return 1;
		}
		else {
			return n*findFact(n-1);
		}
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		//long fact=1;
		//for(int i=1;i<=num;i++) {
			//fact*=i;
		//}
		long Factorial=findFact(num);
		System.out.println("Factorial:"+Factorial);
		sc.close();

	}

}
