package com.stringhandling;

public class StringBufferandBuilder {

	public static void main(String[] args) {
		String s="saipavan";
		StringBuffer sb=new StringBuffer(s);
		System.out.println(sb.reverse());
		
		StringBuilder sb1=new StringBuilder(s);
		System.out.println(sb1.reverse());

	}

}
