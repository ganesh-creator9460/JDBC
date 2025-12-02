package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Retrive_Data {
	
	public String Reterive()
	{
		String query = "select * from student";
		return query;
	}

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		
		Retrive_Data rd = new Retrive_Data();
		String r = rd.Reterive();
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root", "Hkartik579@");
		
		Statement statement = con.createStatement();
		
		ResultSet rs = statement.executeQuery(r);
		
		while(rs.next())
		{
			int rollno = rs.getInt(1);
			System.out.println("Rollno : "+rollno);
			
			String name = rs.getString(2);
			System.out.println("Name : "+name);
			
			int  marks = rs.getInt(3);
			System.out.println("Marks : "+marks);
			
			System.out.println();
		}
		
	}
	
}
