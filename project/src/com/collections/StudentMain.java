package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class StudentMain {

	public static void main(String[] args) {
		List<Student> l=new ArrayList<>();
		l.add(new Student(101,"Sai",100));
		l.add(new Student(102,"Pavan",95));
		l.add(new Student(103,"virat",84));
		l.add(new Student(101,"Sai",96));
		l.add(new Student(104,"Rohit",77));
		l.add(new Student(102,"Pavan",99));
		for(Student s:l) {
			System.out.println(s);
		}
		System.out.println("***********");
		Set<Student> set=new HashSet<>(l);
		List<Student> l1=new ArrayList<>(set);
		Collections.sort(l1);
		for(Student s1:l1) {
			System.out.println(s1);
		}
		System.out.println("***********");
		Collections.sort(l1,new SortByName());
		for(Student s1:l1) {
			System.out.println(s1);
		}
		System.out.println("***********");
		Collections.sort(l1,new SortByMarks());
		for(Student s1:l1) {
			System.out.println(s1);
		}

	}

}
