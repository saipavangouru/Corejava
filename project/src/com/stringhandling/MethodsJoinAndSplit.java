package com.stringhandling;

public class MethodsJoinAndSplit {

	public static void main(String[] args) {
		String s="Sai";
		String s1="Java";
		String s2="Vcube";
		String s3="Java is Simple";
		String nstr=String.join("-", s,s1,s2,s3,"Hi","Hello");
		System.out.println(nstr);
		System.out.println("***************");
		
		//String str="Java is Simple at Vcube";
		String str="Java-is-Simple-at-Vcube";
		//String[] words=str.split("\\s");
		//String[] words=str.split("-");
		String[] words=str.split("-",3);
		int count=0;
		for(int i=0;i<words.length;i++) {
			System.out.println(words[i]);
			count++;
		}
		System.out.println("Total Count of Words:"+count);
		
		

	}

}
