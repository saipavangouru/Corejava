package com.arrays;

public class Array2 {
	public static void main(String[] args) {
		int a[]= {10,20,30};
		int b[]= {40,50,60};
		int alen=a.length;
		int blen=b.length;
		int c[]=new int[alen+blen];
//		for(int i=0;i<a.length;i++) {
//			c[i]=a[i]+b[i];
//		}
		for(int i=0;i<a.length;i++) {
			c[i]=a[i];
		}
		for(int i=0;i<b.length;i++) {
			c[alen+i]=b[i];
		}
		
//		for(int i=0;i<a.length;i++) {
//			c[a.length+i]=a[i]+b[i];
//		}

		for(int c1:c) {
			System.out.print(c1+" ");
		}
	}

}
