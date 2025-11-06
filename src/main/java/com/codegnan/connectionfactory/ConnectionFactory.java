package com.codegnan.connectionfactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {
	static  final String driver_name="com.mysql.cj.jdbc.Driver";
	static final String jdbc_url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName="root";
	static final String password="root";
	public static Connection getConnection() throws SQLException{
		 try {
	            // Load the MySQL JDBC driver explicitly
	            Class.forName("com.mysql.cj.jdbc.Driver");
	        } catch (ClassNotFoundException e) {
	            System.out.println("MySQL Driver not found!");
	            e.printStackTrace();
	        }
		return DriverManager.getConnection(jdbc_url,userName,password);
}
}
