package com.stringhandling;

public class Palindrome {

	public static void main(String[] args) {
		String s[] = { "Madam", "Hello", "livil" };

		for (String s1 : s) {
			String s2 = "";
			for (int i = 0; i < s1.length(); i++) {
				char c = s1.charAt(i);
				s2 = c + s2;
				
			}
			if (s2.equalsIgnoreCase(s1)) {
				System.out.println(s1 + "= true");
			} else {
				System.out.println(s1 + "= false");
			}
		}

	}

}
