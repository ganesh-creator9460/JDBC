package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Bank {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		// load driver class
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		// estsblish connection 
		
		String url = "jdbc:mysql://localhost:3306/Bank";
		String username = "root";
		String password = "Hkartik579@";
		
		Connection con = DriverManager.getConnection(url, username, password);
		
		// create sql query 
		
		String query = "update manager set name='Akash' where name='Amol'";
		
		// create object statement
		
		Statement s = con.createStatement();
		
		// execute query
		
	    s.execute(query);
		
		System.out.println("Data added successfully");
		// close connection
		
		con.close();
	}
}
