package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Insert_Test {
	
	public String insert()
	{
		String query = "insert into student(rollno,name,marks) values(102,'Baban',95);";
		return query;
	}
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		Insert_Test i = new Insert_Test();
		
		String q=i.insert();
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root", "Hkartik579@");
		
		Statement statement = con.createStatement();
		int  data = statement.executeUpdate(q);
		
		if(data == 1)
		{
			System.out.println("Data insert successfully");
		}
		else
		{
			System.out.println("Data not insert");
		}
		
	}

}
