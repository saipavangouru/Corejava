package com.methods;

public class Methods2 {

	public static void main(String[] args) {
		add(10,20);
	}
	static void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
		sub(c,10);
		
	}
	static void sub(int a,int b) {
		int c=a-b;
		System.out.println(c);
		mul(c,10);
	}
	static void mul(int a,int b) {
		int c=a*b;
		System.out.println(c);
		div(c,20);
	}
	static void div(int a,int b) {
		int c=a/b;
		System.out.println(c);
	}

}
