package com.constructors;

public class Bike {
	String model;
	String brand;
	String color;
	double price;
	Bike(){
		System.out.println("No arg Constructor");
	}
	Bike(String model,String brand,String color,double price){
		this.model=model;
		this.brand=brand;
		this.color=color;
		this.price=price;
		
		
	}

	public static void main(String[] args) {
		Bike b=new Bike();
		Bike b1=new Bike("sonet","kia","red",100000.00);
		b.showDetails();
		b1.showDetails();
	}
	void showDetails() {
		System.out.println(model);
		System.out.println(brand);
		System.out.println(color);
		System.out.println(price);
	}

}
