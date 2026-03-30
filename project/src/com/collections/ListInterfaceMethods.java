package com.collections;

import java.util.ArrayList;
import java.util.List;

public class ListInterfaceMethods {

	public static void main(String[] args) {
		List<Integer> l=new ArrayList<>();
		l.add(10);
		l.add(20);
		l.add(30);
		l.add(40);
		l.add(null);
		l.add(null);
		l.add(10);
		l.add(0,50);
		l.add(1,25);
		l.remove(0);
		l.remove(l.indexOf(20));
		System.out.println(l);
	}

}
