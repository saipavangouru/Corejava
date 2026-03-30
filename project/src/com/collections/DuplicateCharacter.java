package com.collections;

import java.util.HashMap;
import java.util.Map;

public class DuplicateCharacter {

	public static void main(String[] args) {
		String s="progrramming";
		char[] ch=s.toCharArray();
		Map<Character,Integer> map=new HashMap<>();
		for(char c:ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1); 
				
			}
			else {
				map.put(c, 1);
			}
		}
		Map<Character,Integer> duplicates=new HashMap<>();
		for(char c:map.keySet()) {
			if(map.get(c)>1) {
				duplicates.put(c, map.get(c));
			}
		}
		System.out.println(duplicates);
		
		
	}

}
