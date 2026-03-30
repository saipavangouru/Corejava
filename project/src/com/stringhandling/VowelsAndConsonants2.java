package com.stringhandling;

import java.util.Scanner;

public class VowelsAndConsonants2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a String:");
		String s=sc.nextLine();
		s=s.toLowerCase();
		char[] ch=s.toCharArray();
		int letterCount=0;
		int digitCount=0;
		int specialCharacterCount=0;
		int vowelsCount=0;
		int consonantsCount=0;
		for(char c:ch) {
			if(Character.isLetter(c)) {
				letterCount++;
				if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u') {
					vowelsCount++;
					
				}
				else {
					consonantsCount++;
				}
			}else if(Character.isDigit(c)) {
				digitCount++;
			}else{
				specialCharacterCount++;
			}
		}
		System.out.println("Letters Count:"+letterCount);
		System.out.println("Digit Count:"+digitCount);
		System.out.println("SpecialCharacter Count:"+specialCharacterCount);
		System.out.println("Vowels Count:"+vowelsCount);
		System.out.println("Consonants Count:"+consonantsCount);
		sc.close();

	}

}
