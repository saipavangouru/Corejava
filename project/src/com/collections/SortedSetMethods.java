package com.collections;

import java.util.SortedSet;
import java.util.TreeSet;

public class SortedSetMethods {

	public static void main(String[] args) {
		SortedSet<Integer> s=new TreeSet<>();
		s.add(20);
		s.add(10);
		s.add(30);
		s.add(50);
		s.add(40);
		System.out.println(s);
		System.out.println(s.first());
		System.out.println(s.last());
        System.out.println(s.reversed());
        System.out.println(s.headSet(30));
        System.out.println(s.tailSet(30));
        System.out.println(s.subSet(20, 50));
        System.out.println(s.getFirst());
        System.out.println(s.getLast());
        System.out.println(s.removeFirst());
        System.out.println(s.removeLast());
        System.out.println(s);
	}   

}
