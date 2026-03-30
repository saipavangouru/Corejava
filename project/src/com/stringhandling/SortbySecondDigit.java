package com.stringhandling;

import java.util.Arrays;

public class SortbySecondDigit {

	public static void main(String[] args) {
		int arr[]= {90,91,82,73,54,66};
		for(int i=0;i<arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				int a=arr[i]%10;
				int b=arr[j]%10;
				if(a>b) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
//		for(int a:arr) {
//			System.out.print(a+" ");
//		}
		System.out.println(Arrays.toString(arr));
	}

}
