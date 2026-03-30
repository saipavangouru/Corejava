package co.java;

public class Student1 {

	public static void main(String[] args) {
		Student s=new Student();
		s.setId(10);
		s.setName("Sai");
		s.setBranch("CSE");
		s.setMarks(83.0);
		
		Student s1=new Student();
		s1.setId(20);
		s1.setName("Pavan");
		s1.setBranch("ECE");
		s1.setMarks(55.0);
		
		Student s2=new Student();
		s2.setId(30);
		s2.setName("Sai Pavan");
		s2.setBranch("EEE");
		s2.setMarks(65.0);
		
		Student s3=new Student();
		s3.setId(40);
		s3.setName("G.Sai Pavan");
		s3.setBranch("CSE-CS");
		s3.setMarks(75.0);
		
		Student s4=new Student();
		s4.setId(40);
		s4.setName("Gouru Sai Pavan");
		s4.setBranch("CSE-DS");
		s4.setMarks(45.0);
		
		Student arr[]= {s,s1,s2,s3,s4};
		for(int i=0;i<arr.length;i++) {
			if(arr[i].getMarks()>50) {
				System.out.println("Student" +(i+1)+ "Id:"+arr[i].getId());
				System.out.println("Student" +(i+1)+ "Name:"+arr[i].getName());
				System.out.println("Student" +(i+1)+ "Branch:"+arr[i].getBranch());
				System.out.println("Student" +(i+1)+ "Marks:"+arr[i].getMarks());
			}
			System.out.println();
			
		}
		
        
	}
	

}
