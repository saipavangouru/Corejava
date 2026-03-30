package com.stringhandling;

public class ReverseOfstring3 {

	public static void main(String[] args) {
		String s="Java is Simple";
		byte[] b=s.getBytes();
		char[] c=s.toCharArray();
		for(int i=b.length-1;i>=0;i--) {
			System.out.print((char)b[i]);
			
		}
		System.out.println();
		for(int i=c.length-1;i>=0;i--) {
			System.out.print(c[i]);
		}
		System.out.println();
		int start=0;
		int end=b.length-1;
		int temp=0;
		while(start<end) {
			temp=b[start];
			b[start]=b[end];
			b[end]=(byte)temp;
			start++;
			end--;
		}
		String rev=new String(b);
		System.out.println(rev);


	}

}
