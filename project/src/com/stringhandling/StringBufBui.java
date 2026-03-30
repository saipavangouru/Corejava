package com.stringhandling;

public class StringBufBui {

	public static void main(String[] args) {
		String s=new String("Hello");
		s.concat("Hi");
		System.out.println(s);//Hello
		s=s.concat("Hii");
		System.out.println(s);//HelloHii
		
		StringBuffer sb=new StringBuffer("Sai");
		sb.append("Pavan");
		System.out.println(sb);//SaiPavan
		
		StringBuilder sb1=new StringBuilder("Sai");
		sb1.append("Pavan");
		System.out.println(sb1);//SaiPavan

	}

}
