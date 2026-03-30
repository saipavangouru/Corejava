package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class MethodIterator {

	public static void main(String[] args) {
		Collection<String> cricketers = new ArrayList<>();
		cricketers.add("Virat");
		cricketers.add("Rohit");
		cricketers.add("Dhoni");
		cricketers.add("Sachin");
		cricketers.add("Hardik");
		cricketers.add("Jasprit");
		cricketers.remove("Dhoni");
		System.out.println(cricketers);

		Iterator<String> itr = cricketers.iterator();
		//itr.remove();
		while(itr.hasNext()) {
			System.out.println(itr.next());
//			if(itr.next().equals("Rohit")) {
//				itr.remove();
//			}
		}
//		System.out.println(cricketers);
		System.out.println("**********");
		
		for(String cricketer:cricketers) {
			System.out.println(cricketer);
		}

	}

}
