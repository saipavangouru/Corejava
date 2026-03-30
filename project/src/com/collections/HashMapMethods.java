package com.collections;

import java.util.HashMap;
import java.util.Map;

public class HashMapMethods {

	public static void main(String[] args) {
		Map<Integer,String> names= new HashMap<>();
		names.put(18, "virat");
		names.put(7, "dhoni");
		names.put(45, "rohit");
		names.put(5, "virat");
		names.put(1, "rahul");
		names.put(7, "msd");
		names.put(null, "java");
		names.put(null, "j2ee");
		names.put(6, null);
		names.put(8, null);
		System.out.println(names);
		System.out.println(names.put(44, "abhishek"));
		System.out.println(names.put(1, "kl"));

	}

}
