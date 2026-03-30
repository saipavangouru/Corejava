package com.constructors;

class User{
	User(String username,String email){
		System.out.println("UserName:"+username);
		System.out.println("E-mail:"+email);
	}
	
}

class Employee extends User{
	Employee(int empid,double sal){
		super("sai","saipavangouru@gmail.com");
		System.out.println("Employee ID:"+empid);
		System.out.println("Employee Salary:"+sal);
		
	}
	
}

public class Manager extends Employee {
	Manager(String dept,int teamsize){
		super(10,30000.00);
		System.out.println("Department:"+dept);
		System.out.println("TeamSize:"+teamsize);
	}

	public static void main(String[] args) {
		Manager m=new Manager("Analyst",100);
		

	}

}
