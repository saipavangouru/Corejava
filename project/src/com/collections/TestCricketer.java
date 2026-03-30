package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestCricketer {

	public static void main(String[] args) {
		Cricketer c1=new Cricketer(18,"Virat",37);
		Cricketer c2=new Cricketer(45,"Rohit",38);
		Cricketer c3=new Cricketer(7,"MSD",42);
		Cricketer c4=new Cricketer(33,"Hardik",30);
		Cricketer c5=new Cricketer(1,"Rahul",32);
		List<Cricketer> cric=new ArrayList<>();
		cric.add(c1);
		cric.add(c2);
		cric.add(c3);
		cric.add(c4);
		cric.add(c5);
		Collections.sort(cric);
        for(Cricketer c:cric) {
        	System.out.println(c);
        }
      
	}

}
