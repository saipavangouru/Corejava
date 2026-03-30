package com.arrays;

import java.util.Scanner;

public class RotationalArray {
	static void reverseArray(int arr[],int s,int e) {
		int temp=0;
		while(s<e) {
		temp=arr[s];
		arr[s]=arr[e];
		arr[e]=temp;
		s++;
		e--;
		}
	}
	static void rotation(int arr[],int r) {
		int start=0;
		int end=arr.length-1;
		reverseArray(arr,start,end);
		reverseArray(arr,start,r-1);
		reverseArray(arr,r,end);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of rotations:");
		int r=sc.nextInt();
		int arr[]= {1,2,3,4,5,6,7,8};
		
		rotation(arr,r);
			
		System.out.println("After Rotation:");
		for(int m:arr) {
			System.out.print(m+" ");
		}
		sc.close();
		
		

	}

}
