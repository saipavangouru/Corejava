package com.oops;

public interface Vcube {
	static final String name="sai";
	int id=56;
	public abstract void classes();
	void labsessions();
	void mockinterviews();
	default void assignment(){
		System.out.println("Writing assignments is important");
		
	}
	static void weeklytest(){
		System.out.println("Writing weeklytest will improve knowledge");
	}
	public static void main(String[] args) {
		System.out.println();
		
	}

}
