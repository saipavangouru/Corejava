package com.collections;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class MaxOccurences {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String s=sc.next();
		int max=1;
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
		Map<Character,Integer> maxOcc=new HashMap<>();
		for(char c:map.keySet()) {
			if(map.get(c)>max) {
				max=map.get(c);
				maxOcc.put(c, max);
			}
		}
		System.out.println(maxOcc);
		sc.close();
	}

}
