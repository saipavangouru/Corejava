package com.methods;

public class Methods3 {

	public static void main(String[] args) {
		int add=add(10,20);
		System.out.println(add);
		int sub=sub(add,10);
		System.out.println(sub);
		int mul=mul(sub,10);
		System.out.println(mul);
		int div=div(mul,10);
		System.out.println(div);
		

	}
	static int add(int a,int b) {
		return a+b;
	}
	static int sub(int a,int b) {
		return a-b;
	}
	static int mul(int a,int b) {
		return a*b;
	}
	static int div(int a,int b) {
		return a/b;
	}



}
