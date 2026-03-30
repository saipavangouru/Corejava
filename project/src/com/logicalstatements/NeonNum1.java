package com.logicalstatements;

public class NeonNum1 {

	public static void main(String[] args) {
		for (int i = 1; i <= 1000; i++) {
			int a = i * i;
			int temp = a;
			int sum = 0;
			while (temp > 0) {
				int n = temp % 10;
				sum = sum + n;
				temp = temp / 10;
			}
			if (sum == i) {
				System.out.println(i);
			}
		}

	}

}
