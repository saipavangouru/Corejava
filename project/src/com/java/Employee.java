package com.java;

public class Employee {
	static {
		System.out.println("Static Block");
		Employee.show();
	}
	{
		System.out.println("instance block");

	}
	
	static void show() {
		System.out.println("Method show");
		Employee e=new Employee();
		e.display();
	}
	void display() {
		System.out.println("Method display");
	}
	

	public static void main(String[] args) {
		System.out.println("Main method");

	}

}
