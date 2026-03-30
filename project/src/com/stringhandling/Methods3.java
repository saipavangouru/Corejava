package com.stringhandling;

public class Methods3 {
	int id=56;
	String name="sai";
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Info: ID:"+id+" Name:"+name;
	}

	public static void main(String[] args) {
		String s="Sai Pavan";
		char[] c=new char[10];
		s.getChars(2, 8, c, 0);
		System.out.println(c);
		
		Methods3 m=new Methods3();
		int a=0x2b2fa4f7;
		System.out.println(m);
		System.out.println(m.toString());
		System.out.println(a);
		System.out.println(m.hashCode());
		System.out.println(System.identityHashCode(m));
		
		
		String s1=new String("sai");
		System.out.println(s1);
		System.out.println(s1.toString());
		System.out.println(s1.hashCode());
		System.out.println(System.identityHashCode(s1));
		

	}

}
