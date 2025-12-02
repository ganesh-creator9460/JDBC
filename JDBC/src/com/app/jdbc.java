package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbc {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		
		//step 1 : Load the driver class
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//step 2 : establish connection with database
		String url = "jdbc:mysql://localhost:3306/JDBC";
		String username = "root";
		String password = "Hkartik579@";		
		
		Connection con = DriverManager.getConnection( url, username, password);
		
		//step 3 : Construct the SQL query
		String query = "insert into student values(1,'ganesh');";
		String alter = "alter table student add column marks int";
		
		//step 4 : Create object of statement
		Statement statement = con.createStatement();	
		
		//step 5 : Submit the SQL query
		
//		statement.execute(query);
		statement.execute(alter);
		
		System.out.println("Data delete Successfully");
				
		//step 6 : close the connection
				con.close();
				
	}
}