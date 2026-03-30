package com.oops;

public abstract class Employee {
	String name;
	double salary;
	public abstract void calcBonus(double salary);

}
class Manager extends Employee{
	
	Manager(String name,double salary){
		this.name=name;
		this.salary=salary;
	}

	@Override
	public void calcBonus(double salary) {
		double bonus=(20*salary)/100;
		double totalsal=salary+bonus;
		System.out.println("Bonus Amount:"+bonus);
		System.out.println("Total Salary:"+totalsal);

	}
	
}

class Developer extends Employee{
	Developer(String name,double salary){
		this.name=name;
		this.salary=salary;
	}

	@Override
	public void calcBonus(double salary) {
		double bonus=(10*salary)/100;
		double totalsal=salary+bonus;
		System.out.println("Bonus Amount:"+bonus);
		System.out.println("Total Salary:"+totalsal);
		
		
	}
	
}
