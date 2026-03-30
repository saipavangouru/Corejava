package com.streamapi;

import java.util.Optional;

public class OptionalClass1 {

	public static void main(String[] args) {
		String[] names= {"sai","pavan","saipavan",null,null};
		for(String name:names) {
			Optional<String> o=Optional.ofNullable(name);
			if(o.isPresent()) {
				System.out.println(name.toUpperCase());
			}
			
		}
		
		Optional<String> o1=Optional.ofNullable("Sai");
		Optional<String> o2=Optional.ofNullable(null);
		System.out.println(o1);
		System.out.println(o2);
		
		System.out.println(o1.isEmpty());
		System.out.println(o1.isPresent());
		System.out.println(o2.isEmpty());
		System.out.println(o2.isPresent());
		System.out.println(o2.orElse("default"));
		System.out.println(o2.orElseGet(()->"lazy"));
	}

}
