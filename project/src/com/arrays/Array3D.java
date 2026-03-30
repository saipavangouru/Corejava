package com.arrays;

public class Array3D {

	public static void main(String[] args) {
//		int arr[][][]= {{{1,2,3},{10,20,30}},
//				        {{4,5,6},{40,50,60}},
//				        {{7,8,9},{70,80,90}}};
		int arr[][][]=new int[3][2][3];
		System.out.println(arr.length);
		System.out.println(arr[0].length);
		System.out.println(arr[0][1].length);
		arr[0][0][0]=10;
		arr[1][1][1]=20;
		arr[2][1][2]=30;
//		for(int i=0;i<arr.length;i++) {
//			for(int j=0;j<arr[i].length;j++) {
//				for(int k=0;k<arr[i][j].length;k++) {
//					System.out.print(arr[i][j][k]+" ");
//				}
//				System.out.println();
//			}
//			System.out.println();
//		}
		for(int[][]n2:arr) {
			for(int[]n1:n2) {
				for(int n:n1) {
					System.out.print(n+" ");
				}
				System.out.println();
			}
			System.out.println();
		}
	}

}
