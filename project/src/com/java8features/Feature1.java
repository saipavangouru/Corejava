package com.java8features;
@FunctionalInterface
interface in1{
	int addition(int m,int n);
}

public class Feature1 {

	public static void main(String[] args) {
//		in1 f=()->{ int a=10;
//		                 int b=20;
//		                 int c=a+b;
//		                 return c;
//			
//		};
//		System.out.println(f.addition());
		//in1 i=(int n)->{return n+n;};
		in1 i=(m,n)->m+n;
		System.out.println(i.addition(6,4));

	}

}
