package com.oops;

import java.util.Scanner;

public class EmpBonus {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Employee type:");
		System.out.println("1.Manager");
		System.out.println("2.Developer");
		System.out.println("Enter Your Choice:");
		int choice=sc.nextInt();
		Employee e=null;
		switch(choice) {
		case 1->{
			System.out.println("Enter Your Name:");
			String name=sc.next();
			System.out.println("Enter Your Base Salary:");
			double salary=sc.nextDouble();
			e=new Manager(name,salary);
			e.calcBonus(salary);
		}
		case 2->{
			System.out.println("Enter Your Name:");
			String name=sc.next();
			System.out.println("Enter Your Base Salary:");
			double salary=sc.nextDouble();
			e=new Developer(name,salary);
			e.calcBonus(salary);
		}
		default->{
			System.out.println("Invalid");
		}
		}
		sc.close();
	
		

	}

}
