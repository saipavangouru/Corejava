package com.database;

import com.database.dto.StudentDTO;

public interface StudentDBInterface {
	public void insertStudent(StudentDTO sdt);
	public void selectAllStudents();
	public void selectById(int sno);
}
