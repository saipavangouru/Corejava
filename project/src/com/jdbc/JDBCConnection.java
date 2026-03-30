package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class JDBCConnection {
	Connection con=null;
	public Connection getConnection() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/world","root","root");
		return con;
	}
	
}
