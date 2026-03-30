 package com.database.dto;

public class StudentDTO {
	
	@Override
	public String toString() {
		return "StudentDTO [sno=" + sno + ", name=" + name + ", marks=" + marks + "]";
	}
	private int sno;
	private String name;
	private int marks;
	public StudentDTO() {
		
	}
	public StudentDTO(int sno, String name, int marks) {
		this.sno = sno;
		this.name = name;
		this.marks = marks;
		
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	
    
}
