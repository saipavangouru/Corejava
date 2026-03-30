package com.oops;

import java.util.Scanner;

public class CalculateArea {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Base and Height:");
		double base = sc.nextDouble();
		double height = sc.nextDouble();
		double areaoftri = area(base, height);
		System.out.println("Area Of Triangle:" + areaoftri);

		System.out.println("Enter Radius:");
		double radius = sc.nextDouble();
		double areaofcircle = area(radius);
		System.out.println("Area of Circle:" + areaofcircle);

		System.out.println("Enter Base and Height:");
		int base1 = sc.nextInt();
		int height1 = sc.nextInt();
		int areaofrec = area(base1, height1);
		System.out.println("Area Of Rectangle:" + areaofrec);

		System.out.println("Enter Side:");
		int side = sc.nextInt();
		int areaofsquare = area(side);
		System.out.println("Area of Square:" + areaofsquare);
		sc.close();
	}

	static double area(double base, double height) {
		return 0.5 * base * height;

	}

	static double area(double r) {
		return Math.PI * r * r;

	}

	static int area(int b, int h) {
		return b * h;

	}

	static int area(int s) {
		return s * s;

	}

}
