package com.multithreading;

public class MethodPriority extends Thread {

	public static void main(String[] args) {
		MethodPriority.currentThread().setPriority(MAX_PRIORITY);
		System.out.println(MethodPriority.currentThread());
		MethodPriority m = new MethodPriority();
		m.start();
		for (int i = 1; i <= 100; i++) {
			System.out.println("main :" + i);
		}

	}

	@Override
	public void run() {
		MethodPriority.currentThread().setPriority(MIN_PRIORITY);
		System.out.println(MethodPriority.currentThread());
		for (int i = 1; i <= 100; i++) {
			System.out.println("run :" + i);
		}
	}

}
