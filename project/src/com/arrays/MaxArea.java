package com.arrays;

public class MaxArea {

	public static void main(String[] args) {
		int arr[] = { 1, 8, 5, 7, 4, 9, 8, 7 };
		int max = 0;

		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				int width = j - i;
				int height = Math.min(arr[i], arr[j]);
				int prod = width * height;
				if (prod > max) {
					max = prod;
				}

			}

		}
		System.out.println("Maximum Area : "+max);

	}

}
