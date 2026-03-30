package com.arrays;

public class Employee1 {

	public static void main(String[] args) {
		Employee e=new Employee(1,"sai",10000.00);
		Employee e1=new Employee(2,"pavan",20000.00);
		Employee e2=new Employee(1,"saipavan",30000.00);
		Employee[] arr=new Employee[3];
		arr[0]=e;
		arr[1]=e1;
		arr[2]=e2;
        for(int i=0;i<arr.length;i++) {
        	System.out.println(arr[i]);
        }
	}

}
