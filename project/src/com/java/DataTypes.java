package com.java;
import java.math.BigInteger;
import java.math.BigDecimal;

public class DataTypes {
	Integer i1=100;
	Character c='A';
	String s="Java";
	

	public static void main(String[] args) {
		DataTypes t=new DataTypes();
		BigInteger bi=new BigInteger("80");
		BigInteger bi1=new BigInteger("80");
		BigDecimal bd=new BigDecimal("10.2");
		BigDecimal sum=new BigDecimal(bi).add(bd);
		System.out.println(t.i1);
		
		System.out.println(t.c);
		System.out.println(t.s);
		System.out.println(sum);
		System.out.println(bi.add(bi1));
		
		

	}


}
