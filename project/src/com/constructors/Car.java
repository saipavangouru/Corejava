package com.constructors;

class Vehicle1 {
	int id;
	String name;
	String color;
	public Vehicle1() {
		System.out.println("no arg constructor from vehicle");
	}
	
	public Vehicle1(int id, String name, String color) {
		
		this.id = id;
		this.name = name;
		this.color = color;
	}

	public static void main(String[] args) {
		System.out.println("main method");
	}
}

public class Car extends Vehicle1 {
	Car() {
		super(1,"activa","white");
		System.out.println("no-arg constructor");

	}

	public static void main(String[] args) {
		Car c = new Car();
		System.out.println("Car Id:"+c.id);
		System.out.println("Car Name:"+c.name);
		System.out.println("Car Color:"+c.color);

	}

}
