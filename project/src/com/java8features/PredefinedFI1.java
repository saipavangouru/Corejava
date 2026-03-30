package com.java8features;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

class Student {
	int id;
	String name;
	double marks;

	Student(int id, String name, double marks) {
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
}

public class PredefinedFI1 {

	public static void main(String[] args) {
		Predicate<Student> p = (st) -> st.marks >= 80;
		Predicate<Student> p1 = (st) -> st.name.contains("t");
		Predicate<Student> p3 = p.and(p1);
		Function<Student,String> f=(st)->{
			String grade="";
			if(st.marks>=90) {
				grade="A";
			}else if(st.marks>=80) {
				grade="B";
			}else if(st.marks>=70){
				grade="C";
			}else if(st.marks>=60) {
				grade="D";
			}else if(st.marks>=35) {
				grade="Pass";
			}
			else {
				grade="Fail";
			}
			return grade;
		};
		Consumer<Student> c = (st) -> {
			System.out.println("Student ID: " + st.id);
			System.out.println("Student Name: " + st.name);
			System.out.println("Student Marks: " + st.marks);
			System.out.println("Student Grade: "+f.apply(st));
			System.out.println("*******************");

		};
		Student s1 = new Student(56, "sai", 100);
		Student s2 = new Student(18, "virat", 94);
		Student s3 = new Student(45, "rohit", 86);
		Student s4 = new Student(7, "dhoni", 77);

		Student[] l = { s1, s2, s3, s4 };
		for (Student s : l) {
			if (p3.test(s)) {
				c.accept(s);

			}
		}

	}

}
