package com.multithreading;

public class MyThread extends Thread {

	public MyThread(String name) {
		super(name);
	}

	@Override
	public void run() {
		for (int i = 0; i < 5; i++) {
			System.out.println("Hello From " + MyThread.currentThread().getName());
		}
	}

	public static void main(String[] args) {
		MyThread m1 = new MyThread("Thread-0");
		MyThread m2 = new MyThread("Thread-1");
		MyThread m3 = new MyThread("Thread-2");
		MyThread m4 = new MyThread("Thread-3");

		m1.start();
		m2.start();
		m3.start();
		m4.start();
		

	}

}
