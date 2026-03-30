package com.multithreading;

class Numbers1 implements Runnable {
	@Override
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println("Numbers: " + i);
		}

	}
}

class Alphabets1 implements Runnable {

	@Override
	public void run() {
		for (char c = 'A'; c <= 'E'; c++) {
			System.out.println("Alphabets :" + c);
		}

	}

}

class SpecialChar1 implements Runnable {

	@Override
	public void run() {
		char ch[] = { '*', '&', '^', '%', '?' };
		for (char c : ch) {
			System.out.println("Special Characters: " + c);
		}

	}

}

public class MultipleThreadsRunnable {

	public static void main(String[] args) {
		Numbers n = new Numbers();
		Thread t = new Thread(n);
		Alphabets a = new Alphabets();
		Thread t1 = new Thread(a);
		SpecialChar c = new SpecialChar();
		Thread t2 = new Thread(c);
		t.start();
		t1.start();
		t2.start();

	}
}
