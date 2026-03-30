package com.arrays;

public class UniqueElements {

	public static void main(String[] args) {
		int[] arr= {1,4,3,6,7,8,3,2,9,2};
		for(int i=0;i<arr.length;i++) {
			boolean isUnique=true;
			for(int j=0;j<arr.length;j++) {
				if(i!=j && arr[i]==arr[j]) {
					isUnique=false;
					break;
				}
			}
			if(isUnique) {
				System.out.print(arr[i]+" ");
			}
			
		}

	}

}
