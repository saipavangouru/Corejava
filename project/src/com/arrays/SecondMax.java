package com.arrays;

import java.util.Arrays;

public class SecondMax {

	public static void main(String[] args) {
		int arr[]= {5,3,2,1,9,4};
		Arrays.sort(arr);
		int n=arr.length;
		int max=arr[n-1];
		int secondMax=0;
		for(int i=arr[n-2];i>=0;i--) {
			if(arr[i]!=max) {
				secondMax=arr[i];
				break;
			}
		}
		System.out.println("Second Maximum Number from an Array is:"+secondMax);

	}

	

}
