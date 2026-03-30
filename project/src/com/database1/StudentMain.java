package com.database1;

import com.database.StudentDB;
import com.database.dto.StudentDTO;

public class StudentMain {

	public static void main(String[] args) {
		StudentDTO sdt=new StudentDTO();
		sdt.setSno(5);
		sdt.setName("virat");
		sdt.setMarks(100);
		System.out.println(sdt);
		StudentDB sdb = new StudentDB();
		sdb.insertStudent(sdt);
		//sdb.selectAllStudents();
		//sdb.selectById(3);

	}

}
