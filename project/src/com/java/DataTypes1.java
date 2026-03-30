package com.java;
class Employee1{
	int empid=29;
	String name="ahdn";
	double sal=48000.0;
	Address address=new Address();
}
class Address{
	String name="kjjd";
}


public class DataTypes1 {
	public static void main(String[] args) {
		Employee1 e=new Employee1();
		System.out.println(e.empid);
		System.out.println(e.name);
		System.out.println(e.sal);
		System.out.println(e.address.name);
		

	}

}
