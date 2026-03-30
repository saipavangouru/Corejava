 package com.streamapi;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateApi1 {
	static final String OLD_FORMAT="dd/mm/yyyy";
	static final String NEW_FORMAT="yyyy-mm-dd";

	public static void main(String[] args) throws ParseException {
		long millis=System.currentTimeMillis();
		System.out.println(millis);
		Date date=new Date(millis);
		System.out.println(date);
		Date date1=new Date();
		System.out.println(date1);
		
		String s="123";
		int s1=Integer.parseInt(s);
		System.out.println(s+12);
		System.out.println(s1+12);
		
		String oldDateString="07/02/2026";
		String newDateString;
		
		SimpleDateFormat sdf=new SimpleDateFormat(OLD_FORMAT);
		Date d=sdf.parse(oldDateString);//text to date->parse
		sdf.applyPattern(NEW_FORMAT);
		newDateString=sdf.format(d);//date to text->format
		System.out.println("Old Date: "+oldDateString);
		System.out.println("New Date: "+newDateString);
		

	}

}
