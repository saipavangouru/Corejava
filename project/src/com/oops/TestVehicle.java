package com.oops;

public class TestVehicle {

	public static void main(String[] args) {
		Car c=new Car("Audi",150);
		Bike b=new Bike("Yamaha R15",120);
		Truck t=new Truck("Volvo Truck",80);
		
		c.start();
		c.openSunroof();
		c.stop();
		System.out.println();
		b.start();
		b.doaWheelie();
		b.stop();
		System.out.println();
		
		t.start();
		t.loadCargo();
		t.stop();
		
		

	}

}
