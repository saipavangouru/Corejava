package com.arrays;

public class ArrayGraph {

	public static void main(String[] args) {
		int arr[]= {3,4,6,2,3,5,7};
		int max=0;
		for(int i=0;i<arr.length;i++) {
			int left=i-1;  int right=i+1;
			int count=1;
			
			for (int j = left; j >=0; j--) {
				if(arr[i]<=arr[j]) {
					count++;
				}else {
					break;
				}
			}
			
			for (int j = right; j < arr.length; j++) {
				if(arr[i]<=arr[j]) {
					count++;
				}else {
					break;
				}
			}
			
			int area = arr[i]*count;
			if(area>max) {
				max=area;
				
			}
			
			
		}
		System.out.println("Maximum Area:"+max);

	}

}
