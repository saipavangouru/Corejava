package com.java8features;

import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class PredefinedFI {

	public static void main(String[] args) {
		Predicate<Integer> p=i->i%2==0;
		System.out.println(p.test(10));
		System.out.println(p.test(7));
		
		Predicate<String> p1=s->s.contains("s");
		System.out.println(p1.test("sai"));
		System.out.println(p1.test("virat"));
		System.out.println("**********");
		
		
		Function<Integer,Integer> f=i->i*i;
		System.out.println(f.apply(5));
		System.out.println(f.apply(9));
		
		Function<String,Integer> f1=s->s.length();
		System.out.println(f1.apply("sai"));
		
		Function<String,String> f2=s->s.toUpperCase();
		System.out.println(f2.apply("sai"));
		System.out.println("**********");
		
		
		Consumer<Integer> c=i->System.out.println(i*i);
		c.accept(10);
		
		Consumer<String> c1=s->System.out.println(s.toUpperCase());
		c1.accept("pavan");
		System.out.println("**********");
		
		
		Supplier<String> s=()->{
			return "Hi,Hello";
		};
		System.out.println(s.get());
		
		Supplier<Date> s1=()-> new Date();
		System.out.println(s1.get());
		
		

	}

}
