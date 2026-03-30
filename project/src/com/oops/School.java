package com.oops;

public class School {

	public static void main(String[] args) {
		Student s = new Student();
		s.setName("sai");
		s.setAge(22);
		s.setMarks(96);
		s.setAge(-4);
		s.setMarks(200);
		show(s);
	}

	public static void show(Student s) {
		System.out.println(s.getName());
		System.out.println(s.getAge());
		System.out.println(s.getMarks());
	}

}
