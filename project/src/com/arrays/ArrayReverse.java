package com.arrays;

public class ArrayReverse {

	public static void main(String[] args) {
		int arr[]= {1010,1000,2000,1050};
		for(int a:arr) {
			
			String s="";
			while(a!=0) {
				int rem=a%10;
				s+=rem;
				a/=10;
				
			}
			System.out.print(s+" ");
			
		}

	}

}
