package com.constructors;

public class Students {
	int id;
	String name;
	int marks;

	Students(int id, String name) {
		this.id=id;
		this.name = name;
	}
	
	Students(Students s1){
		this.id=s1.id;
		this.name=s1.name;
	}
	
	Students(Students s2,int marks){
		this.id=s2.id;
		this.name=s2.name;
		this.marks=marks;
	}
	

	public static void main(String[] args) {
		Students s = new Students(10,"sai");
		System.out.println("Original Student:");
		s.show();
		Students s1 = new Students(s);
		System.out.println("Copied Student:");
        s1.show();
        Students s2=new Students(s1,100);
        System.out.println("Student with Marks:");
        s2.show();
   
	}
	
	void show() {
		System.out.println("ID:"+id);
		System.out.println("Name:"+name);
		System.out.println("Marks:"+marks);
	}

}
