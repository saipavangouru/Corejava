package com.stringhandling;

import java.util.Arrays;

public class SortStringArray {

	public static void main(String[] args) {
		String s[] = { "ab", "ecd", "cd", "klmnop", "rtgy" };

		for (int i = 0; i < s.length; i++) {
			for (int j = i + 1; j < s.length; j++) {
				if (s[i].length() > s[j].length()) {
					String str = s[i];
					s[i] = s[j];
					s[j] = str;
				}
			}

		}
		System.out.println(Arrays.toString(s));
	}
}
