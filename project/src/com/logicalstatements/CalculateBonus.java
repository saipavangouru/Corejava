package com.logicalstatements;

import java.util.Scanner;

public class CalculateBonus {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Employee Name:");
		String name=sc.next();
		System.out.println("Enter Monthly Salary:");
		double salary=sc.nextDouble();
		System.out.println("Enter Years of Experience:");
		int experience=sc.nextInt();
		
		if(experience<2) {
			double bonus=(5*salary)/100;
			double total_salary=salary+bonus;
			System.out.println("Bonus amount:"+bonus);
			System.out.println("Total Salary:"+total_salary);
		}
		else if(experience>=2 && experience<5) {
			double bonus=(10*salary)/100;
			double total_salary=salary+bonus;
			System.out.println("Bonus amount:"+bonus);
			System.out.println("Total Salary:"+total_salary);
		}
		else if(experience>=5 && experience<10) {
			double bonus=(15*salary)/100;
			double total_salary=salary+bonus;
			System.out.println("Bonus amount:"+bonus);
			System.out.println("Total Salary:"+total_salary);
		}
		else if(experience>=10) {
			double bonus=(20*salary)/100;
			double total_salary=salary+bonus;
			System.out.println("Bonus amount:"+bonus);
			System.out.println("Total Salary:"+total_salary);
		}
	}

}
