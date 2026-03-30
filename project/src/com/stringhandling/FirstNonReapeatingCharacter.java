package com.stringhandling;

public class FirstNonReapeatingCharacter {

	public static void main(String[] args) {
		String s="swiss";
		for(int i=0;i<s.length();i++) {
			int count=0;
			char c=s.charAt(i);
			for(int j=0;j<s.length();j++) {
				if(s.charAt(j)==c) {
					count++;
				}
			}
			if(count==1) {
				System.out.println(c);
				break;
			}
		}
		

	}

}
