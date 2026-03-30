package co.java;

import java.util.Scanner;

public class DecimalToBinary {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);	
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		int n=num;
		int r=0;
		String binary="";
		while(n>0) {
			r=n%2;
			n=n/2;
			binary=r+binary;
		}
		System.out.println(binary);
        sc.close();
	}

}
