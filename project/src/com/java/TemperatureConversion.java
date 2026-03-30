package com.java;
import java.util.Scanner;
public class TemperatureConversion {

	public static void main(String[] args) {
		//int f;
		Scanner sc=new Scanner(System.in);
		int c=sc.nextInt();
		int f=(c*9/5)+32;
		System.out.println("Temperature in Fahrenheit:"+f);

	}

}
