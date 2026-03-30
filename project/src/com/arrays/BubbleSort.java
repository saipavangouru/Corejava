package com.arrays;

public class BubbleSort {

	public static void main(String[] args) {
		int arr[] = { 10, 5, 20, 15, 30 };
		int temp = 0;
		int count=0;
		int count1=0;
		for (int i = 0; i < arr.length; i++) {
			count++;
			boolean status = false;
			for (int j = 0; j < arr.length - 1 - i; j++) {
				count1++;
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					status = true;
				}

			}

			if (!status) {
				break;
			}
		}
		System.out.println("count:"+count);
		System.out.println("count1:"+count1);
		for (int m : arr) {
			System.out.print(m + " ");
		}

	}

}
