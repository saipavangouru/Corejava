package com.java8features;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class MethodFlatMap {

	public static void main(String[] args) {
		List<List<String>> l=Arrays.asList(
				Arrays.asList("a","b"),
				Arrays.asList("c","d"),
				Arrays.asList("e")
				);
		List<String> l1=l.stream()
				         .flatMap(List::stream)
				         .collect(Collectors.toList());
		System.out.println(l1);
		
		List<String> sentences=Arrays.asList("Hello world","java stream flatmap");
		List<String> words=sentences.stream()
				                    .flatMap(s->Arrays.stream(s.split(" ")))
                                    .collect(Collectors.toList());
		System.out.println(words);
	}

}
