package com.collections;

import java.util.IdentityHashMap;
import java.util.Map;

//HashMap internally uses equals method to compare the string.
//identityHashMap internally uses == operator to compare the string.
public class IdentityHashMapMethods {

	public static void main(String[] args) {
		Map<String,String> map=new IdentityHashMap<>();
//		String s1="sai";
//		String s2="sai";
		String s1=new String("sai");
		String s2=new String("sai");
		
		map.put(s1, "java");
		map.put(s2,"jdbc");
		
		System.out.println(map);
	}

}
