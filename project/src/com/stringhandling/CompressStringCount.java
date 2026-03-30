package com.stringhandling;

public class CompressStringCount {

	public static void main(String[] args) {
		String s = "aaabbcccc";
		String res = "";
		int count = 1;
		for (int i = 0; i < s.length() - 1; i++) {
			char c = s.charAt(i);

			if (c == s.charAt(i + 1)) {
				count++;
			} else {
				res = res + c + count;
				count = 1;
			}

		}
		res = res + s.charAt(s.length() - 1) + count;
		System.out.println(res);

	}

}
