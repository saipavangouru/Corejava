package com.arrays;

public class ArrayDecimalToBinary {
	public static void main(String[] args) {
		int arr[] = { 5, 10, 15, 20 };
		System.out.print("{");
		for (int i = 0; i < arr.length; i++) {
			String binary = binary(arr[i]);
			System.out.print(binary);
			if (i < arr.length - 1) {
				System.out.print(",");
			}
		}
		System.out.print("}");

	}

	public static String binary(int n) {
		String bin = "";
		int r = 0;
		while (n != 0) {
			r = n % 2;
			n /= 2;
			bin = r + bin;
		}
		return bin;
	}
}
