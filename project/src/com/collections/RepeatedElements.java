package com.collections;

import java.util.ArrayList;
import java.util.List;

public class RepeatedElements {

	public static void main(String[] args) {
		List<Integer> l = new ArrayList<>();
		l.add(4);
		l.add(3);
		l.add(2);
		l.add(7);
		l.add(8);
		l.add(2);
		l.add(3);
		l.add(1);
		List<Integer> result=new ArrayList<>();
		for(int i=0;i<l.size();i++) {
			for(int j=i+1;j<l.size();j++) {
				if(l.get(i).equals(l.get(j))) {
					result.add(l.get(i));
				}
			}
		}
		System.out.println(result);
		

	}

}
