package com.multithreading;

class Numbers extends Thread {
	@Override
	public void run() {
		for (int i = 1; i <= 5; i++) {
			System.out.println("Numbers: " + i);
		}
	}
}

class Alphabets extends Thread {
	@Override
	public void run() {
		for (char c = 'A'; c < 'D'; c++) {
			System.out.println("Alphabets: " + c);
		}
	}
}

class SpecialChar extends Thread {
	@Override
	public void run() {
		char[] ch = { '@', '#', '$', '!', '&' };
		for (char c : ch) {
			System.out.println("Special Characters: "+c);
		}
	}
}

public class Multiplethreads {

	public static void main(String[] args) {
		Numbers n = new Numbers();
		Alphabets a=new Alphabets();
		SpecialChar s=new SpecialChar();
		n.start();
		a.start();
		s.start();

	}

}
