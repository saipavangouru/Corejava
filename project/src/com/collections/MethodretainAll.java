package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class MethodretainAll {

	public static void main(String[] args) {
		Collection<String> fruits=new ArrayList<>();
		fruits.add("Mango");
		fruits.add("Banana");
		fruits.add("Orange");
		fruits.add("Apple");
		fruits.add("Watermelon");
		
		Collection<String> vegetables=new ArrayList<>();
		vegetables.add("Tomato");
		vegetables.add("Potato");
		vegetables.add("Banana");
		vegetables.add("Brinjal");
		vegetables.add("BitterGuard");
		
		boolean f=fruits.retainAll(vegetables);
		System.out.println(f);
		System.out.println(fruits);
		System.out.println(vegetables);
	}

}
