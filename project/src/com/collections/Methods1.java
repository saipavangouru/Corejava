package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Methods1 {

	public static void main(String[] args) {
		Collection <Integer> num1=new ArrayList<>();
		System.out.println(num1.hashCode());//1
		
		Collection <Integer> num2=new ArrayList<>();
		num2.add(10);
		System.out.println(num2.hashCode());//41=31*1+10
		
		Collection <Integer> num3=new ArrayList<>();
		num3.add(10);
		num3.add(20);
		System.out.println(num3.hashCode());//1291=31*41+20
		System.out.println("***********");
		
		Collection <String> s=new ArrayList<>();
		System.out.println(s.hashCode());//1
		
		Collection <String> s1=new ArrayList<>();
		s1.add("sai");
		s1.add("pavan");
		System.out.println(s1.hashCode());
		
		Collection <String> s2=new ArrayList<>();
		s2.add("sai");
		s2.add("pavan");
		System.out.println(s1.hashCode());
		
		System.out.println(s1.equals(s2));

	}

}
