package com.java8features;

import java.util.function.Function;

public class MethodandThen {

	public static void main(String[] args) {
		Function<Integer,Integer> f=i->i*i;
		Function<Integer,Integer> f1=i->i+i;
        System.out.println(f.andThen(f1).apply(3));
        System.out.println(f1.andThen(f).apply(3));
	}

}
