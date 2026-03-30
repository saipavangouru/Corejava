package com.stringhandling;

public class Methods2 {

	public static void main(String[] args) {
		String s="Vcube";
		String s1="Java";
		System.out.println(s.contentEquals("Vcube"));
		System.out.println(s1.contentEquals("java"));
		
		char c[]= {'s','a','i','p','a','v','a','n'};
		String str=new String(c);
		String str1=String.copyValueOf(c);
		String str2=String.valueOf(c);
		System.out.println(str);
		System.out.println(str1);
		System.out.println(str2);

	}

}
