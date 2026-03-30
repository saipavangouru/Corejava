package com.arrays;

public class Array2D {

	public static void main(String[] args) {
		int arr[][]=new int[2][3];
		//int arr[][] = {{10,20,30},{2,3,4}};
		System.out.println(arr.length);
		System.out.println(arr[0].length);
		System.out.println(arr[1].length);
		arr[0][0] = 10;
		arr[1][2] = 20;
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr[i].length;j++) {
//				System.out.print(arr[i][j]+" ");
//			}
//			System.out.println();
//		}
		for (int[] n1 : arr) {
			for(int n:n1) {
				System.out.print(n+" ");
			}
            System.out.println();
		}
	}

}
