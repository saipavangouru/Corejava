package com.methods;

import java.util.Scanner;

public class Employee {
	static Scanner sc=new Scanner(System.in);
	
    public static void main(String[] args) {
    	System.out.println("Enter Employee name:");
 
    	String empname=ename();
    	System.out.println("Employee name:"+empname);
    	
    	System.out.println("Enter Employee id:");
    	System.out.println("Employee name:"+eid());
    	
    	System.out.println("Enter Employee sal:");
    	System.out.println("Employee name:"+sal());
    	
    	System.out.println("Enter Employee dept:");
    	System.out.println("Employee dept:"+dName());
		
    	System.out.println("Enter Employee gender:");
    	System.out.println("Employee gender:"+egen());
    }
    static String ename() {
    	String empname=sc.next();
    	return empname;
    	
    }
    static int eid() {
    	int empid=sc.nextInt();
    	return empid;
    }
    static double sal() {
    	int salary=sc.nextInt();
    	return salary;
    }
    static String dName() {
    	String deptName=sc.next();
    	return deptName;
    }
    static char egen() {
    	char empgen=sc.next().charAt(0);
    	return empgen;
    }
}
