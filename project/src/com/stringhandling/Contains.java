package com.stringhandling;

public class Contains {

	public static void main(String[] args) {
		String names[]= {"Abhishek","Gill","Tilak","Surya","Hardik","Varun","Jaiswal","Sanju Samson","Kuldeep","Arshdeep","Srikanth"};
//		for(String name:names) {
//			if(name.contains("k")) {
//				System.out.println(name);
//				
//			}
//			System.out.println("**********");
//			if(name.contains("ee")) {
//				System.out.println(name);
//				
//			}
//			System.out.println("#########");
//			if(name.toLowerCase().contains("a")) {
//				System.out.println(name);
//				
//			}
//			System.out.println("&&&&&&&&&");
//			if(name.toUpperCase().contains("A")) {
//				System.out.println(name);
//				
//			}
//		}
		for(String name:names) {
			if(name.startsWith("A")||name.startsWith("S")&&name.endsWith("h")||name.endsWith("k")) {
				System.out.println(name);
			}
			
//			if((name.startsWith("A")||name.startsWith("S"))&&(name.endsWith("h")||name.endsWith("k"))) {
//				System.out.println(name);
//			}
		}
	}

}
