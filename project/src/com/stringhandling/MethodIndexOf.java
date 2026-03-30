package com.stringhandling;

public class MethodIndexOf {

	public static void main(String[] args) {
		String s="Sai Pavan Java Sai Pavan";
		System.out.println(s.indexOf('a'));
		System.out.println(s.indexOf('a',s.indexOf('a')+1));
		System.out.println(s.indexOf('a',s.indexOf('a',s.indexOf('a')+1)+1));
		System.out.println(s.indexOf('a',s.indexOf('a',s.indexOf('a',s.indexOf('a')+1)+1)+1));
		System.out.println(s.indexOf('a',s.indexOf('a',s.indexOf('a',s.indexOf('a',s.indexOf('a')+1)+1)+1)+1));
        System.out.println(s.indexOf("avan"));
        System.out.println(s.indexOf("avan",s.indexOf("avan")+1));
	}

}
