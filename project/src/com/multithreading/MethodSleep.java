package com.multithreading;
//class SThread extends Thread{
//	@Override
//	public void run() {
//		for(int i=0;i<=5;i++){
//			try {
//				Thread.sleep(500);
//			} catch (InterruptedException e) {
//				e.printStackTrace();
//			}
//			System.out.println("run.....");
//		}
//		
//	}
//}

public class MethodSleep{

	public static void main(String[] args) {
		Thread s=new Thread(){
			public void run() {
				for(int i=0;i<=5;i++){
					try {
						Thread.sleep(500);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
					System.out.println("run.....");
				}
				
			}

			};
		s.start();
		s.interrupt();
		

	}
	

}
