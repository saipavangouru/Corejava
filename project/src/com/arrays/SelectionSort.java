package com.arrays;

public class SelectionSort {

	public static void main(String[] args) {
		int arr[]= {20,10,30,5,15,25,3};
		int temp=0;
		for(int i=0;i<arr.length;i++) {
			int min=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[j]<arr[min]) {
					min=j;
				}
				
			}
			temp=arr[i];
			arr[i]=arr[min];
			arr[min]=temp;
		}
		for(int m:arr) {
			System.out.print(m+" ");
		}

	}

}
