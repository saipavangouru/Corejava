package com.arrays;

public class ProductArray {

	public static void main(String[] args) {
		int arr[]= {1,0,3,4};
		int product=1;
		int i=0;
		while(i<arr.length) {
			if(arr[i]!=0) {
				product*=arr[i];
			}
			i++;
			
			
		}
		for(int a:arr) {
			if(a==0) {
				System.out.print(0+" ");
			}
			if(a!=0) {
				int sum=product/a;
				System.out.print(sum+" ");
				
			}
			
		}
		
		
		
			
			
		
		
		

	}

}
