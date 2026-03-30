package com.multithreading;

public class MethodYield extends Thread {

	public static void main(String[] args) {
		MethodYield m=new MethodYield();
		m.start();
		for(int i=0;i<=10;i++) {
			System.out.println("Main Thread");
		}

	}
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			Thread.yield();
			System.out.println("Child Thread");
		}
		
	}

}
