package com.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


import com.database2.DBConnection;

public class StudentDAO {
	Connection con=null;
	public void insertStudentDetails() throws Exception {
		DBConnection db=new DBConnection();
		con=db.getConnection();
		PreparedStatement ps=con.prepareStatement("insert into student1 values(?,?,?)");
		ps.setInt(1, 103);
		ps.setString(2, "virat");
		ps.setInt(3, 100);
		int n=ps.executeUpdate();
		if(n>0) {
			System.out.println("1 row affected");
		}else {
			System.out.println("Something went wrong");
		}
		
	}
	
	public void getStudentDetails() throws Exception {
		DBConnection db=new DBConnection();
		con=db.getConnection();
		PreparedStatement ps=con.prepareStatement("select * from student1");
		ResultSet rs=ps.executeQuery();
		while(rs.next()) {
			System.out.println(rs.getInt("sid")+" : "+rs.getString("sname")+" : "+rs.getInt("marks"));
		}
	}
	
	public void deleteStudentById() throws Exception {
		DBConnection db=new DBConnection();
		con=db.getConnection();
		PreparedStatement ps=con.prepareStatement("delete from student1 where sid=?");
		ps.setInt(1, 103);
		int n=ps.executeUpdate();
		if(n>0) {
			System.out.println("1 row affected");
		}else {
			System.out.println("Something went wrong");
		}
		
	}
	
	public void updateStudentById(int sid) throws Exception {
		DBConnection db=new DBConnection();
		con=db.getConnection();
		PreparedStatement ps=con.prepareStatement("update student1 set sname='gourusaipavan' where sid=?");
		ps.setInt(1, sid);
		int n=ps.executeUpdate();
		if(n>0) {
			System.out.println("1 row affected");
		}else {
			System.out.println("Something went wrong");
		}
		
	}
 
}
