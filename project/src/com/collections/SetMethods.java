package com.collections;

import java.util.HashSet;
import java.util.Set;

public class SetMethods {

	public static void main(String[] args) {
		Set<Integer> s=new HashSet<>();
		s.add(10);//10%16=10
		s.add(1);//1%16=1
		s.add(32);//32%16=0
		s.add(51);//51%16=3
		s.add(3);//3%16=3
		s.add(68);//68%16=4
		System.out.println(s);
		
		Set<String> s1=new HashSet<>();
		s1.add("j2se");
		s1.add("j2ee");
		s1.add("JDBC");
		s1.add("Spring");
		s1.add("Servlets");
		System.out.println(s1);
	}

}
