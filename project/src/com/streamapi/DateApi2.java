package com.streamapi;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class DateApi2 {

	public static void main(String[] args) {
		LocalDateTime ldt=LocalDateTime.of(2026, 2, 7, 5, 4);
		System.out.println("Current Date and Time: "+ldt);
		System.out.println("Date After six months: "+ldt.plusMonths(6));
		System.out.println("Date Before six months: "+ldt.minusMonths(6));
		LocalDateTime ldt1=LocalDateTime.now();
		System.out.println(ldt1);
		
		int m=ldt1.getMonthValue();
		int d=ldt1.getDayOfMonth();
		int y=ldt.getYear();
		
		int hr=ldt1.getHour();
		int min=ldt.getMinute();
		int s=ldt1.getSecond();
		System.out.printf("%d-%d-%d-%d:%d:%d\n",d,m,y,hr,min,s);
		//System.out.println();
		System.out.println("***************");
		
		LocalDate date=LocalDate.now();
		System.out.println("Current Date: "+date);
		

		int m1=date.getMonthValue();
		int d1=date.getDayOfMonth();
		int y1=date.getYear();
		System.out.printf("Current Date: %d-%d-%d\n",d1,m1,y1);
		
		LocalTime time=LocalTime.now();
		System.out.println("Current Time: "+time);
		
		int hr1=time.getHour();
		int min1=time.getMinute();
		int s1=time.getSecond();
		System.out.printf("Current Time: %d:%d:%d\n",hr1,min1,s1);
	}

}
