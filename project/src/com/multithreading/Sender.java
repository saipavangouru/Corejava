package com.multithreading;

public class Sender {
	public static void main(String args[]) {
		System.out.println("main method");
		Sender s=new Sender();
		s.send("hi");
	}
	public void send(String msg) {
		synchronized(this) {
			System.out.println("Sending\t" + msg);
			try {
				Thread.sleep(1000);
			}

			catch (Exception e) {
				System.out.println("Thread interrupted.");
			}

			System.out.println("\n" + msg + "Sent");
			
		}
		
	}
	
}
