package com.java8features;
interface  TestA { 
	 void  m1(); 
} 
//@FunctionalInterface 
interface  TestB  extends  TestA { 
//public void m2(); 
} 
public class Feature3 {

	public static void main(String[] args) {
		TestB a = ()->System.out.println("m1");
		a.m1();
		

	}

}
