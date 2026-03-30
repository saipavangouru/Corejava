package com.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class TestCricketer1 {

	public static void main(String[] args) {
		Cricketer1 c1=new Cricketer1(18,"Virat",37);
		Cricketer1 c2=new Cricketer1(45,"Rohit",38);
		Cricketer1 c3=new Cricketer1(7,"MSD",42);
		Cricketer1 c4=new Cricketer1(33,"Hardik",30);
		Cricketer1 c5=new Cricketer1(1,"Rahul",32);
		List<Cricketer1> cric=new ArrayList<>();
		cric.add(c1);
		cric.add(c2);
		cric.add(c3);
		cric.add(c4);
		cric.add(c5);
		
		Comparator<Cricketer1> cric1=new Comparator<Cricketer1>() {


			@Override
			public int compare(Cricketer1 o1, Cricketer1 o2) {
				if(o1.age<o2.age) {
					return -1;
				}
				else if(o1.age>o2.age) {
					return 1;
				}else {
					return 0;
				}
			}
			
		};
		Collections.sort(cric,cric1);
        for(Cricketer1 c:cric) {
        	System.out.println(c);
        }

	}

}
