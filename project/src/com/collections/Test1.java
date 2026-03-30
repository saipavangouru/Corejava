package com.collections;

import java.util.ArrayList;
import java.util.List;

public class Test1 {

	public static void main(String[] args) {
		ArrayList<Integer> list=new ArrayList<>();
		List<Integer> list1=list;
		list.add(10);
		list.add(40);
		list.add(50);
		//list.remove(1);
		System.out.println(list.containsAll(list1));

	}

}
