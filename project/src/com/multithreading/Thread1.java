package com.multithreading;

public class Thread1 extends Thread {

	public static void main(String[] args) {
		Thread1 t=new Thread1();
		t.start();
		System.out.println("main method");
		for(int i=0;i<=10;i++) {
			System.out.println("main: "+i);
		}
		

	}
	public void run() {
		System.out.println("run method");
		for(int i=0;i<=10;i++) {
			System.out.println("run: "+i);
		}
	}

}
