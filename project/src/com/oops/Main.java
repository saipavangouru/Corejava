package com.oops;

public class Main {

	public static void main(String[] args) {
		Person p = new Person();
		p.setName("sai");
		p.setAge(22);
		p.setEmail("sai@gmail.com");
		show(p);

	}

	static void show(Person p) {
		System.out.println(p.getName());
		System.out.println(p.getAge());
		System.out.println(p.getEmail());

	}

}
