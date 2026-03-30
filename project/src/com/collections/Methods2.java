package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Methods2 {

	public static void main(String[] args) {
		Collection <Character> c=new ArrayList<>();
		System.out.println(c.isEmpty());//true
		if(c.isEmpty()) {
			c.add('A');
			c.add('B');
			c.add('C');
			c.add('D');
		}
		System.out.println(c.isEmpty());//false
		System.out.println(c);
		
		Object[] arr=c.toArray();
		for(Object o:arr) {
			System.out.println(o);
		}
		
		System.out.println(c.size());

	}

}
