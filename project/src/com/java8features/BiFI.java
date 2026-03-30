package com.java8features;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.IntPredicate;

public class BiFI {

	public static void main(String[] args) {
		BiPredicate<Integer,Integer> bip=(i1,i2)->i1*i2%2==0;
		System.out.println(bip.test(2, 3));
		System.out.println(bip.test(3,3));
		
		BiFunction<String,String,Integer> bif=(s1,s2)->s1.length()+s2.length();
		System.out.println(bif.apply("sai", "pavan"));
		
		BiConsumer<String,String> bic=(c1,c2)->{
			System.out.println(c1.toUpperCase());
			System.out.println(c2.toLowerCase());
		};
		bic.accept("sai", "PAVAN");
		
		IntPredicate ip=(i)->i%10==0;
		System.out.println(ip.test(5));
		
			
		
	}

}
