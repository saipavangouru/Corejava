package com.oops;

public interface Discount {
	void discount(double amount);

}

class RegularCustomer implements Discount{

	@Override
	public void discount(double amount) {
		double finalAmount=amount-(0.1*amount);
		System.out.println("Total Purchase Amount:"+amount);
		System.out.println("Discount for Regular Customer is 10%");
		System.out.println("Final Bill Amount:"+finalAmount);
		
	}
	
}

class PremiumCustomer implements Discount{

	@Override
	public void discount(double amount) {
		double finalAmount=amount-(0.2*amount);
		System.out.println("Total Purchase Amount:"+amount);
		System.out.println("Discount for Premium Customer is 20%");
		System.out.println("Final Bill Amount:"+finalAmount);
		
	}
	
}
