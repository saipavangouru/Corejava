package com.logicalstatements;

import java.util.Scanner;

public class Palindrome {
	static boolean palin(int i) {
		boolean status=false;
		int temp=i;
		int rev = 0;
		while (temp > 0) {
			int r = temp % 10;
			rev = rev * 10 + r;
			temp = temp / 10;
		}
		if(rev==i) {
			status=true;
		}
		return status;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		for(int i=100;i<=200;i++) {
			if(palin(i)) {
				System.out.println(i);
			}
		}
		//int num = sc.nextInt();
		//boolean status=palin(num);
		/*if(status) {
			System.out.println("Given Number is Palindrome");
		}
		else {
			System.out.println("Given Number is not a Palindrome");
		}*/
		
        sc.close();
	}

}
