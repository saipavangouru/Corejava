package com.collections;

import java.util.Map;
import java.util.WeakHashMap;

//HashMap is dominating Garbage Collector, where Garbage Collector is dominating WeakHashMap.
class Student1 {
	@Override
	public String toString() {

		return "student";
	}

	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method");
	}

}

public class WeakHashMapImplementation {

	public static void main(String[] args) throws InterruptedException {
		Student1 s = new Student1();
		Map<Object, String> map = new WeakHashMap<>();
		map.put(s, "sai");
		System.out.println(map);
		s = null;
		System.gc();
		Thread.sleep(2000);
		System.out.println(map);

	}

}
