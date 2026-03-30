package com.methods;

import java.util.Scanner;

public class Methods5 {
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) { 
		 
		String fname=fullName();
		System.out.println("full name:"+fname);
		
	}
	public static String firstName() {
		System.out.println("Enter First Name");
		String fname=sc.next();
		return fname;
	}
	public static String lastName() {
		System.out.println("Enter Last Name:");
		String lname=sc.next();
		return lname;
	}
	public static String fullName() {
		String s=firstName();
		String s1=lastName();
		String s3=s.concat(" ").concat(s1); 
	    return s3;
	}
	

}
