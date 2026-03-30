package com.collections;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CocurrentHashMapImplementation {

	public static void main(String[] args) {
//		Map<Integer,Character> map=new HashMap<>();
//		map.put(1, 'A');
//		map.put(2, 'B');
//		for(Integer a:map.keySet()) {
//			//System.out.println(a);
//			map.put(3, 'C');//ConcurrentModificationException
//		}
//		System.out.println(map);
		Map<Integer,Character> map=new ConcurrentHashMap<>();
		map.put(1, 'A');
		map.put(2, 'B');
		for(Integer a:map.keySet()) {
			System.out.println(a);
			map.put(3, 'C');//allowed
		}
		System.out.println(map);

	}
	

}
