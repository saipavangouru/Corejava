package com.arrays;

public class MatrixZero {

	public static void main(String[] args) {
		int arr[][]= {{1,1,0},{1,1,1},{0,1,1}};
		int r=arr.length;
		int c=arr[0].length;
		 
		boolean[] row=new boolean[r];
		boolean[] col=new boolean[c];
		
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				if(arr[i][j]==0) {
					row[i]=true;
					col[j]=true;
					
				}
			}
		}
		for(int i=0;i<r;i++) {
			if(row[i]) {
				for(int j=0;j<c;j++) {
					arr[i][j]=0;
				}
			}
		}
		
		for(int j=0;j<c;j++) {
			if(col[j]) {
				for(int i=0;i<r;i++) {
					arr[i][j]=0;
				}
			}
		}
		for(int i=0;i<r;i++) {
			for(int j=0;j<c;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}

}
