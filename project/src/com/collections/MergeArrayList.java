package com.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MergeArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> list1=new ArrayList<>();
		list1.add(1);
		list1.add(20);
		list1.add(44);
		list1.add(20);
		list1.add(8);
		//list1.add(1,30);
		
		ArrayList<Integer> list2 =new ArrayList<>();
		list2.add(55);
		list2.add(1);
		list2.add(67);
		list2.add(8);
		list2.add(55);
		
		Set<Integer> list3=new HashSet<>();
		list3.addAll(list1);
		list3.addAll(list2);
//		for(int i=0;i<list1.size();i++) {
//			list3.add(list1.get(i));
//		}
//		for(int i=0;i<list2.size();i++) {
//			list3.add(list2.get(i));
//		}
		System.out.println(list3);
	}

}
