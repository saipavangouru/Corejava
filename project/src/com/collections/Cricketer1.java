package com.collections;

public class Cricketer1 {
	int jerseyno;
	String name;
	int age;
	public Cricketer1(int jerseyno, String name, int age) {
		this.jerseyno = jerseyno;
		this.name = name;
		this.age = age;
	}
	@Override
	public String toString() {
		return "Cricketer1 [jerseyno=" + jerseyno + ", name=" + name + ", age=" + age + "]";
	}

}
