package com.constructors;

public class Student {
	int id;
	int age;
	String name;
	double marks;

	Student() {
		this(101);
		System.out.println("no arg constuctor");
	}

	Student(int id) {
		this(id,21);
		System.out.println("one parameterized constructor");
		this.id=id;

	}

	Student(int id, int age) {
		this(id,age,"sai");
		System.out.println("two parameterized constructor");
        this.age=age;
	}

	Student(int id, int age, String name) {
		this(id,age,name,98);
		System.out.println("three parameterized constructor");
		this.name=name;

	}

	Student(int id, int age, String name, double marks) {
		System.out.println("four parameterized constructor");
		this.marks=marks;

	}

	public static void main(String[] args) {
		Student s = new Student();
		s.studentDetails();
	}

	void studentDetails() {
		System.out.println("Student ID:"+id);
		System.out.println("Student Age:"+age);
		System.out.println("Student Name:"+name);
		System.out.println("Student Marks:"+marks);

	}

}
