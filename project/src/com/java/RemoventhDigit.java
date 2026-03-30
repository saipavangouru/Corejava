package com.java;

public class RemoventhDigit {

	public static void main(String[] args) {
		int a = 1332134124;
		int n = 1;

		int temp = a;
		long max = 0;
		long place = 1;

		while (temp > 0) {
			if (temp % 10 == n) {
				long l = a / (place * 10);
				long r = a % place;
				long num = l * place + r;
				System.out.println(num);

				if (num > max) {
					max = num;
				}
			}
			temp = temp / 10;
			place = place * 10;
		}
		System.out.println("Big Number: " + max);

	}

}
