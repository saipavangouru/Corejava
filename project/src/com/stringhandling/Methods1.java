package com.stringhandling;

public class Methods1 {

	public static void main(String[] args) {
		String s="saipavan";
		System.out.println(s.codePointAt(2));
		System.out.println(s.codePointBefore(2));
		System.out.println(s.codePointCount(2,5));
		System.out.println("******************");
		
		String s1="Sanju";
		String s2="Samson";
		System.out.println(s1.compareTo(s2));
		
		String s3="saipavan";
		String s4="sai";
		System.out.println(s3.compareTo(s4));
		
		String s5="sai";
		String s6="saipavan";
		System.out.println(s5.compareTo(s6));
		
		String s7="Java";
		String s8="java";
		System.out.println(s7.compareTo(s8));
		System.out.println(s7.compareToIgnoreCase(s8));
		
		

	}

}
