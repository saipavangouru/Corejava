 package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SqlException {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		// Loading Driver Class
		Class.forName("com.mysql.cj.jdbc.Driver");
		System.out.println("Driver Class Loaded Successfully");
		// Establish Connection
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/world", "root", "root");
		// Create Statement
		Statement stmt = con.createStatement();

		String sql = "select * from salgrade";
		ResultSet rs = stmt.executeQuery(sql);

		while (rs.next()) {
			System.out.println("grade: " + rs.getInt(1));
			System.out.println("losal: " + rs.getInt(2));
			System.out.println("hisal: " + rs.getInt(3));
			
			System.out.println("*************************************");

		}

		
		// Close All Resources
		con.close();
		stmt.close();
		rs.close();

	}

}
