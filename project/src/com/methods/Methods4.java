package com.methods;

import java.util.Scanner;

public class Methods4 {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("Enter a value:");
		int a=sc.nextInt();
		System.out.println("Enter b value:");
		int b=sc.nextInt();
		int add=addition(a,b);
		System.out.println("a+b="+add);
		
		System.out.println("Enter c value:");
		int c=sc.nextInt();
		int sub=subtraction(add,c);
		System.out.println("add-c="+sub);
		
		System.out.println("Enter d value:");
		int d=sc.nextInt();
		int mul=multiplication(sub,d);
		System.out.println("sub*d="+mul);
		
		System.out.println("Enter e value:");
		int e=sc.nextInt();
		int div=division(mul,e);
        System.out.println("mul/e="+div);
	}
	static int addition(int a,int b) {
		int add=a+b;
		return add;
	}
	static int subtraction(int a,int b) {
		int sub=a-b;
		return sub;
	}
	static int multiplication(int a,int b) {
		int mul=a*b;
		return mul;
	}
	static int division(int a,int b) {
		int div=a/b;
		return div;
	}

}
