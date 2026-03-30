package com.java;

public class ObjectCount {
	static int count=0;
	{
	count+=1;
	}
	public static void main(String[] args) {
		
		ObjectCount ob1=new ObjectCount();
		ObjectCount ob2=new ObjectCount();
		ObjectCount ob3=new ObjectCount();
		System.out.println(count);
		
		
	}
	
}
