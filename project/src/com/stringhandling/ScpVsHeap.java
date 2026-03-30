package com.stringhandling;

public class ScpVsHeap {

	public static void main(String[] args) {
		String name="sai";//1 object
		String name1="sai";//0 object
		System.out.println(name==name1);
		String name2=new String("pavan");//2 object
		String name3=new String("pavan");//1 object
		System.out.println(name2==name3);

	}

}
