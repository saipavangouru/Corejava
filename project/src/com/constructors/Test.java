package com.constructors;

public class Test {
	public static void main(String[] args) {
		ElectricCar ec=new ElectricCar("FourWheeler","Tesla",85);
		
	}
}
	

class Vehicle{
	//String type;
	Vehicle(String type){
		//this.type=type;
		System.out.println("Vehicle Class,Type:"+type);
		
	}
	
}
class Car1 extends Vehicle{
	//String brand;
	Car1(String type,String brand){
		super(type);
		//this.brand=brand;
		System.out.println("Car Class,Brand:"+brand);
	}
	
}
class ElectricCar extends Car1{
	//int batteryCapacity;
	ElectricCar(String type,String brand,int batteryCapacity){
		super(type,brand);
		//this.batteryCapacity=batteryCapacity;
		System.out.println("ElectricCar Class,BatteryCapacity:"+batteryCapacity);
	}
	
	
}

