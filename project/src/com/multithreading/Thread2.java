package com.multithreading;

public class Thread2 implements Runnable {

	public static void main(String[] args) {
		Thread2 t = new Thread2();
		Thread r = new Thread(t);
		r.start();
		System.out.println("main method");
		for (int i = 0; i <= 10; i++) {
			System.out.println("main: " + i);
		}

	}

	@Override
	public void run() {
		System.out.println("run method");
		for (int i = 0; i <= 10; i++) {
			System.out.println("run: " + i);
		}

	}

}
