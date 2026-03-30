package com.stringhandling;

public class RemoveTarget {

	public static void main(String[] args) {
		String s="1231";
		char k='1';
		int max=0;
		boolean found=false;
		for(int i=0;i<s.length();i++) {
			if(s.charAt(i)==k) {
				found=true;
			
			String temp="";
			for(int j=0;j<s.length();j++) {
				if(j!=i) {
					temp=temp+s.charAt(j);
				}
			}
			int val=Integer.parseInt(temp);
			System.out.println(val);
			if(val>max) {
				max=val;
			}
			}
		}
		if(found) {
			System.out.println("Max:"+max);
		}
	}
	

}
