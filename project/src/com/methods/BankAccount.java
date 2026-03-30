package com.methods;

public class BankAccount {
	static int currentamount=10000;
	
	static int balance() {
		int currentamount=deposit();
		return currentamount;
	}
	
	
	static int withdraw() {
		int withdraw=currentamount;
		int wd=withdraw-2000;
		return wd;
	}
	
	static int deposit() {
		int dep=withdraw();
		int deposit=dep+1500;
		return deposit;
	}
	
	

	public static void main(String[] args) {
		System.out.println("Current Balance:"+balance());
		

	}

}
