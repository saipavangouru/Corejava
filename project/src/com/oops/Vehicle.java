package com.oops;

public class Vehicle {
	String name;
	int speed;
	Vehicle(String name,int speed){
		this.name=name;
		this.speed=speed;
	}
	
	void start() {
		System.out.println(name+" is starting");
		
	}
	void stop() {
		System.out.println(name+" is stopping");
	}

	
}
class Car extends Vehicle{
	Car(String name,int speed){
		super(name,speed);
	}
	void openSunroof() {
		System.out.println(name+" is opening the sunroof");
	}
	
}
class Bike extends Vehicle{
	Bike(String name,int speed){
		super(name,speed);
	}
	void doaWheelie() {
		System.out.println(name+" is doing a wheelie");
	}
	
}
class Truck extends Vehicle{
	Truck(String name,int speed){
		super(name,speed);
	}
	void loadCargo() {
		System.out.println(name+" is loading cargo");
	}
}
