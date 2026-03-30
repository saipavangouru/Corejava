package com.java8features;
interface in2{
	void multiplication(int a,int b);
}

public class Feature2 {

	public static void main(String[] args) {
		in2 i=(a,b)->System.out.println(a*b);
		i.multiplication(2,3);

	}

}
