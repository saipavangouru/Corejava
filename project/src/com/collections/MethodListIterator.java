package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class MethodListIterator {

	public static void main(String[] args) {
		List<String> l=new ArrayList<>();
		l.add("j2se");
		l.add("j2ee");
		l.add("Spring");
		l.add("SpringBoot");
		l.add("j2ee");
		l.add("MicroServices");
		System.out.println(l.subList(0, 3));
		System.out.println(l.indexOf("j2ee"));
		System.out.println(l.lastIndexOf("j2ee"));
		Iterator<String> itr=l.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("***********");
		ListIterator<String> lstr=l.listIterator();
		while(lstr.hasNext()) {
			System.out.println(lstr.next());
		}
		System.out.println("------------");
		while(lstr.hasPrevious()) {
			System.out.println(lstr.previous());
		}
	}

}
