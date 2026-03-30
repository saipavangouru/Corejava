package com.collections;

import java.util.LinkedList;
import java.util.Queue;

public class QueueMethods {

	public static void main(String[] args) {
		Queue<Integer> q=new LinkedList<>();
//		q.add(10);
//		q.add(30);
//		q.add(20);
//		q.add(50);
//		q.add(40);
//		
//		System.out.println(q.remove());
//		System.out.println(q.element());
//		System.out.println(q);
		
		q.offer(10);
		q.offer(30);
		q.offer(20);
		q.offer(50);
		q.offer(40);
		
		System.out.println(q.poll());
		System.out.println(q.peek());
		System.out.println(q);
	}

}
