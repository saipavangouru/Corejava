package com.java;

public class RemoventhDigit1 {

	public static void main(String[] args) {
		int a = 1332134124;
		char n = '1';
		String num = String.valueOf(a);
		long max = 0;
		for (int i = 0; i < num.length(); i++) {
			if (num.charAt(i) == n) {
				String newNum = num.substring(0, i) + num.substring(i + 1);
				long value = Long.parseLong(newNum);
				System.out.println(value);
				if (value > max) {
					max = value;
				}
			}
		}
		System.out.println("Big Number: " + max);

	}

}
