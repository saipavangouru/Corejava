package com.multithreading;

public class Thread3 extends Thread {

	public static void main(String[] args) {
		Thread3 t=new Thread3();
		t.start();
		Thread3.currentThread().setName("sai");
		System.out.println(Thread3.currentThread());
		System.out.println(Thread3.currentThread().getName());
		System.out.println(Thread3.currentThread().getThreadGroup());

	}
	@Override
	public void run() {
		System.out.println(Thread3.currentThread());
		System.out.println(Thread3.currentThread().getName());
	}

}
