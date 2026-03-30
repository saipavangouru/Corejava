package com.arrays;

public class Array3 {

	public static void main(String[] args) {
		int arr[]= {1,2,3,0,4,5,0,6,7,0,8};
		
		for(int i=0;i<arr.length;i++) {
			int temp=0;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==0) {
					temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
				
			}

			
		}
		for(int n:arr) {
			System.out.print(n+" ");
		}

	}

}
