package com.collections;

public class Cricketers {

	int jerseyno;
	String name;
	int age;
	public Cricketers(int jerseyno, String name, int age) {
		this.jerseyno = jerseyno;
		this.name = name;
		this.age = age;
	}
	@Override
	public String toString() {
		return "Cricketers [jerseyno=" + jerseyno + ", name=" + name + ", age=" + age + "]";
	}
	
	
}
