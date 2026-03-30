package com.collections;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CricketersMain {

	public static void main(String[] args) {
		Cricketers c1=new Cricketers(18,"Virat",37);
		Cricketers c2=new Cricketers(7,"MSD",42);
		Cricketers c3=new Cricketers(45,"Rohit",39);
		
		List<Cricketers> l=new ArrayList<>();
		l.add(c1);
		l.add(c2);
		l.add(c3);
		
		Iterator<Cricketers> itr=l.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}

	}

}
