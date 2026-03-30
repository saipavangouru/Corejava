package com.collections;

import java.util.ArrayList;

public class ArrayListExample {

	public static void main(String[] args) {
		ArrayList<String> l = new ArrayList<>();
		l.add("Tom");
		l.add("James");
		l.add("Praveen");
		l.add("Ramesh");
		l.add("Harry");
		System.out.println(l);
		String searchname = "Tom";
		if (l.contains(searchname)) {
			System.out.println(searchname + " exists in the list");
		} else {
			System.out.println(searchname + " doesn't exists in the list");
		}

	}

}
