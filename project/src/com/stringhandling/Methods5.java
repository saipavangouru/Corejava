package com.stringhandling;

public class Methods5 {

	public static void main(String[] args) {
		String s="100";
		System.out.println(s+10);//10010
		int a=Integer.parseInt(s);
		System.out.println(a+10);//110
		
		String s1="9392770777";
		System.out.println(s1+20);//939277077720
		long a1=Long.parseLong(s1);
		System.out.println(a1+20);//9392770797
		
		int a2=100;
		long a3=200;
		float a4=300F;
		System.out.println(""+a2+a3+a4);
		String s2=String.valueOf(a2);
		String s3=String.valueOf(a3);
		String s4=String.valueOf(a4);
		System.out.println(s2+s3+s4);


	}

}
