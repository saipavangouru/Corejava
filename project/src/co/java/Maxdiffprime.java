package co.java;

import java.util.Scanner;

public class Maxdiffprime {
	public static boolean isPrime(int n) {
		if (n <= 1) {
			return false;
		}
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				return false;
			}
		}
		return true;
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num = sc.nextInt();
		if (!isPrime(num)) {
			System.out.println("Given Number is not Prime");
		}
		int prevnum = prevprime(num);
		int nextnum = nextprime(num);
		System.out.println("Previous Prime of " + num + " is: " + prevnum);
		System.out.println("Next Prime of " + num + " is: " + nextnum);

		int prevdiff = num - prevnum;
		int nextdiff = nextnum - num;
		System.out.println("Difference with " + prevnum + " is: " + prevdiff);
		System.out.println("Difference with " + nextnum + " is: " + nextdiff);

		if (prevdiff > nextdiff) {
			System.out.println("Max difference prime = " + prevnum);
		} else {
			System.out.println("Max difference prime = " + nextnum);
		}
	}

	static int prevprime(int n) {
		int prev = n - 1;
		while (prev > 1) {
			if (isPrime(prev)) {
				return prev;
			}
			prev--;
		}
		return -1;
	}

	static int nextprime(int n) {
		int next = n + 1;
		while (true) {
			if (isPrime(next)) {
				return next;
			}
			next++;
		}
	}
}
