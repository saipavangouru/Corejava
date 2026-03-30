package com.arrays;

public class Array1 {

	public static void main(String[] args) {
		//int[] a=new int[5];
		int a[]= {5,4,6,3};
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum+=a[i];
		}
		System.out.println("Sum Of Elements:"+sum);

	}

}
