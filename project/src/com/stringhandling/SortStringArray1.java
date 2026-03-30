package com.stringhandling;

import java.util.Arrays;

public class SortStringArray1 {

	public static void main(String[] args) {
		String s[]= {"cat","apple","banana","act"};
		//Arrays.sort(s);
		for(int i=0;i<s.length;i++) {
			for(int j=i+1;j<s.length;j++) {
				if(s[i].compareTo(s[j])>0) {
					String temp=s[i];
					s[i]=s[j];
					s[j]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(s));
//		for(String c:s) {
//			System.out.print(c+" ");
//		}

	}

}
