package com.arrays;

import java.util.Scanner;

public class ArrayString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Size of the Array:");
		int size = sc.nextInt();
		String names[] = new String[size];
		sc.nextLine();
		System.out.println("Enter Array Elements:");
		for (int i = 0; i < size; i++) {
			names[i] = sc.nextLine();
		}
		for (String s : names) {
			if (s.startsWith("s") || s.endsWith("h") || s.contains("a")) {
				System.out.println(s);
			}
		}
		sc.close();
	}
}
