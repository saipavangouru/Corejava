package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class Methods {

	public static void main(String[] args) {
		Collection <String> mens=new ArrayList<>();
		mens.add("Virat");
		mens.add("Rohit");
		mens.add("Dhoni");
		mens.add("Sachin");
		//mens.clear();
		System.out.println(mens);
		System.out.println(mens.contains("Rohit"));
		
		Collection <String> womens=new ArrayList<>();
		womens.add("Smriti");
		womens.add("Harman");
		womens.add("Shafali");
		womens.add("Jemimah");
		
		Collection <String> cricketers=new ArrayList<>();
		cricketers.addAll(mens);
		cricketers.addAll(womens);
		
		System.out.println(cricketers);
		System.out.println(cricketers.containsAll(mens));
		
		for(String cricketer:cricketers) {
			System.out.println(cricketer);
		}
		
		cricketers.removeAll(womens);
		System.out.println(cricketers);

	}

}
