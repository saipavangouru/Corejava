package com.arrays;

import java.util.Scanner;

public class MaxandMin {

	public static void main(String[] args) {
		//int arr[]= {20,30,10,40,50,25};
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Array Size:");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Elements:");
		for(int i=0;i<size;i++) {
			arr[i]=sc.nextInt();
		}
		int min=arr[0];
		int max=arr[0];
		for(int m:arr) {
			if(m<min) {
				min=m;
			}
			else if(m>max) {
				max=m;
			}
		}
		System.out.println("Minimum Number:"+min);
		System.out.println("Maximum Number:"+max);
        sc.close();
        
        
	}

}
