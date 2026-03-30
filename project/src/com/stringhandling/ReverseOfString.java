package com.stringhandling;

import java.util.Scanner;

public class ReverseOfString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String:");
		String s = sc.next();
		String s1 = "";
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			s1 = c + s1;
		}
		System.out.println(s1);
		if (s.equalsIgnoreCase(s1)) {
			System.out.println("The given String is Palindrome");
		} else {
			System.out.println("The given String is not a Palindrome");
		}
		sc.close();
	}

}
