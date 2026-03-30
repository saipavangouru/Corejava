package com.stringhandling;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
		String s="listen";
		String s1="silent";
		s=s.toLowerCase();
		s1=s1.toLowerCase();
		if(s.length()!=s1.length()) {
			return;
		}
		char c[]=s.toCharArray();
		char c1[]=s1.toCharArray();
	    Arrays.sort(c);
	    Arrays.sort(c1);
	    if(Arrays.equals(c, c1)) {
	    	System.out.println(s+" and "+s1+" are anagrams");
	    }else {
	    	System.out.println(s+" and "+s1+" are not anagrams");
	    }

	}

}
