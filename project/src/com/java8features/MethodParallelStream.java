package com.java8features;

import java.util.Arrays;
import java.util.List;

public class MethodParallelStream {

	public static void main(String[] args) {
		List<String> l=Arrays.asList("Johhn","Jack","Will","Joe","Jane");
		l.parallelStream()
		.forEach(s->System.out.println(Thread.currentThread().getName()+"-"+s));

	}

}
