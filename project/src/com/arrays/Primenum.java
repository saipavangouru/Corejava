package com.arrays;

import java.util.Scanner;

public class Primenum {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Array Size:");
		int size = sc.nextInt();
		int arr[] = new int[size];
		System.out.println("Enter Array Elements:");
		for (int i = 0; i < size; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("Prime numbers from the Array are:");
		for (int n : arr) {
			boolean isPrime = true;
			if (n <= 1) {
				isPrime = false;
			}
			for (int i = 2; i < n; i++) {
				if (n % i == 0) {
					isPrime = false;
					break;
				}
			}
			if (isPrime) {
				System.out.print(n+" ");
				
			}
		}
		sc.close();
	}

}
