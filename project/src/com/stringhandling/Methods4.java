package com.stringhandling;

public class Methods4 {

	public static void main(String[] args) {
		String s="Java";
		String s1=new String("Java");
		s1=s1.intern();
		//s=s.intern();
		System.out.println(s==s1);
		
		System.out.println("************");
		
		String str="";
		String str1=" ";
		String str2=null;
		
		System.out.println(str.isEmpty());
		System.out.println(str.isBlank());
		
		System.out.println(str1.isEmpty());
		System.out.println(str1.isBlank());
		
		System.out.println(str2.isEmpty());
		System.out.println(str2.isBlank());

	}

}
