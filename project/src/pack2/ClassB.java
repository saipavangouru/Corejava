package pack2;

import pack1.ClassA;

public class ClassB extends ClassA {

	public void display() {

		System.out.println("Accessing from subclass in another package:");
		System.out.println("ID: " + id);

		System.out.println("Name: " + name);
		showDetails();
	}

	public static void main(String[] args) {

		ClassB obj = new ClassB();
		obj.display();

		ClassA a = new ClassA();

		a.showDetails();
	}
}
