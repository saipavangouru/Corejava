package com.oops;

public class StudentDetails {
	void display(String name) {
		System.out.println("Name of the Student:" + name);
	}

	void display(String name, int age) {
		System.out.println("Name of the Student:" + name);
		System.out.println("Age:" + age);
	}

	void display(String name, int age, String course) {
		System.out.println("Name of the Student:" + name);
		System.out.println("Age:" + age);
		System.out.println("Course:" + course);
	}

	public static void main(String[] args) {
		StudentDetails s = new StudentDetails();
		System.out.println("Case-1.Only Name");
		s.display("Sai");
		System.out.println("\nCase-2.Name and Age");
		s.display("Pavan", 22);
		System.out.println("\nCase-3.Name,Age and Course");
		s.display("Sai Pavan", 23, "JFS");

	}

}
