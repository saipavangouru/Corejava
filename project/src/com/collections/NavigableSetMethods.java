package com.collections;

import java.util.NavigableSet;
import java.util.TreeSet;

public class NavigableSetMethods {

	public static void main(String[] args) {
		NavigableSet<Integer> n=new TreeSet<>();
		n.add(1000);
		n.add(800);
		n.add(900);
		n.add(700);
		n.add(650);
		n.add(430);
		n.add(990);
		n.add(750);
		n.add(550);
		System.out.println(n);
		System.out.println(n.ceiling(430));
		System.out.println(n.floor(650));
        System.out.println(n.lower(500));
        System.out.println(n.higher(430));
        System.out.println(n);
	}

}
