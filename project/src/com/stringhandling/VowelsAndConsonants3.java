package com.stringhandling;

import java.util.Scanner;

public class VowelsAndConsonants3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String s=sc.nextLine();
		s=s.toLowerCase();
		char[] ch=s.toCharArray();
		int vowelsCount=0;
		int consonantsCount=0;
		for(char c:ch) {
			switch(c) {
			case 'a':
			case 'e':
			case 'i':
			case 'o':
			case 'u':
				vowelsCount++;
				break;
			default:
				consonantsCount++;
				
			}
		}
		System.out.println("Vowels Count:"+vowelsCount);
		System.out.println("Consonants Count:"+consonantsCount);
		sc.close();

	}

}
