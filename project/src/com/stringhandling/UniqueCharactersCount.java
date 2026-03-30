package com.stringhandling;

public class UniqueCharactersCount {

	public static void main(String[] args) {
		String s[]={"Tommy","James","Praveen","Ramesh","Harry Potter"};
		for(String c:s) {
			String unique="";
			for(int i=0;i<c.length();i++) {
				char ch=c.charAt(i);
				if(unique.indexOf(ch)==-1) {
					unique+=ch;
				}
			}
			System.out.println(c+"-"+unique+"-count: "+unique.length());
			
		}


	}

}
