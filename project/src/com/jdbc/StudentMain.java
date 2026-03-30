package com.jdbc;

public class StudentMain {

	public static void main(String[] args) throws Exception {
		StudentDAO sd=new StudentDAO();
		//sd.insertStudentDetails();
		//sd.getStudentDetails();
		//sd.deleteStudentById();
		sd.updateStudentById(102);
		

	}

}
