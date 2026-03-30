package com.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.database.dto.StudentDTO;
import com.database2.DBConnection;

public class StudentDB implements StudentDBInterface {

	public void insertStudent(StudentDTO sdt) {
		try {
			DBConnection db = new DBConnection();
			Connection con = db.getConnection();
			PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");
			ps.setInt(1, sdt.getSno());
			ps.setString(2, sdt.getName());
			ps.setInt(3, sdt.getMarks());
			int n = ps.executeUpdate();

			if (n > 0) {
				System.out.println(n + " rows affected");
			} else {
				System.out.println("Something went wrong!!");
			}
		} catch (Exception e) {

			System.out.println(e);
		}

	}

	public void selectAllStudents() {
		try {
			DBConnection db = new DBConnection();
			Connection con = db.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from student");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt("sno") + " : " + rs.getString("name") + " : " + rs.getInt("marks"));
			}

		} catch (Exception e) {
			System.out.println(e);
		}

	}
	
	public void selectById(int sno) {
		try {
			DBConnection db = new DBConnection();
			Connection con = db.getConnection();
			PreparedStatement ps = con.prepareStatement("select * from student where sno=?");
			ps.setInt(1, sno);
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				System.out.println(rs.getInt("sno") + " : " + rs.getString("name") + " : " + rs.getInt("marks"));
			}

		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
