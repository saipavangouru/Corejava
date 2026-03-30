package com.collections;

import java.util.Stack;

public class StackMethods {

	public static void main(String[] args) {
		Stack<String> s=new Stack<>();
		s.push("J2SE");
		s.push("J2EE");
		s.push("JDBC");
		s.push("JPA");
		s.push("Spring");
		System.out.println(s);
		System.out.println(s.pop());
		System.out.println(s);
		System.out.println(s.peek());
		System.out.println(s);
		System.out.println(s.search("JDBC"));
		System.out.println(s.empty());

	}

}
