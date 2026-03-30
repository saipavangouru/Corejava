package com.oops;

public class VcubeInstitute {

	public static void main(String[] args) {
		Vcube j=new JavaVcube();
		Vcube p=new PythonVcube();
		
		j.classes();
		j.labsessions();
		j.mockinterviews();
		j.assignment();
		JavaVcube.weeklytest();
		
		
		System.out.println();
		
		p.classes();
		p.labsessions();
		p.mockinterviews();
		p.assignment();
		
		System.out.println();
		
		Vcube.weeklytest();
		String name=p.name;
		int id=j.id;
		System.out.println("Name:"+name);
		System.out.println("id:"+id);
		
		
	}

	

}
