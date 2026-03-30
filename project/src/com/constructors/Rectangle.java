package com.constructors;

class Shape{
	//String type;
	Shape(){
		System.out.println("Shape Created");
	}
	Shape(String type){
		//this.type=type;
		System.out.println("Shape Type:"+type);
	}
}
public class Rectangle extends Shape {
	//double length;
	//double breadth;
	Rectangle(){
		super();
		System.out.println("Rectangle Created");
		
	}
	Rectangle(String type,double length,double breadth){
		super(type);
		//this.length=length;
		//this.breadth=breadth;
		double area=length*breadth;
		System.out.println("Length:"+length);
		System.out.println("Breadth:"+breadth);
		System.out.println("Area:"+area);
		
	}

	public static void main(String[] args) {
		new Rectangle();
		new Rectangle("Rectangle",10,5);
		
	}

}
