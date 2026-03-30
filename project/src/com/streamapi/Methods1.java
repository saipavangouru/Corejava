package com.streamapi;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Methods1 {

	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(10, 20, 40, 20, 15, 53, 34, 65, 15, 26);
		Stream<Integer> s = l.stream();
		List<Integer> l1 = s.filter(i -> i % 2 == 0).map(i1 -> i1 + 10).sorted().distinct().limit(3)
				.collect(Collectors.toList());
		System.out.println(l);
		l1.forEach(System.out::println);
		System.out.println("************");

		List<Integer> l2 = Arrays.asList(1, 5, 4, 8, 10);
		int sum = l2.stream().filter(n -> n % 2 == 0).map(i -> i * 2).reduce(0, Integer::sum);
		System.out.println(sum);
        

		List<String> s1 = Arrays.asList("A","BB","CC");
		s1.stream().map(String::length)
		.forEach(s2->System.out.print(s1));

	}

}
