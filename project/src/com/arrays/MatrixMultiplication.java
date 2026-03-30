package com.arrays;

public class MatrixMultiplication {

	public static void main(String[] args) {
		int a[][]= {{1,2,3},{4,5,6}};
		int b[][]= {{7,8},{9,10},{11,12}};
		int res[][]=new int[a.length][b[0].length];
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<b[0].length;j++) {
				res[i][j]=0;
				for(int k=0;k<a[0].length;k++) {
					res[i][j]+=a[i][k]*b[k][j];
				}
			}
		}
		for(int n1[]:res) {
			for(int n:n1) {
				System.out.print(n+" ");
			}
			System.out.println();
		}
		

	}

}
