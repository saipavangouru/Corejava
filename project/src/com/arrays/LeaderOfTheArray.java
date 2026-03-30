package com.arrays;

public class LeaderOfTheArray {

	public static void main(String[] args) {
		int arr[]= {1,17,16,14,15,4,3};
		int n=arr.length-1;
		int leader=arr[0];
		System.out.print(leader+" ");
		for(int i=n-1;i>0;i--) {
			if(arr[i]>leader) {
				leader=arr[i];
				System.out.print(leader+" ");
			}
		}
		
		

	}

}
