package com.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Insert_Using_Scanner {
	
	public String insert(int rollno,String name)
	{
		String query = "insert into student (rollno,name) values("+rollno+" , '"+name+"')";
		return query;
	}
	
	public String update(int rollno,int marks)
	{
		String update = "update student set marks ="+ marks+" where rollno = '"+rollno+"';";
		return update;
	}
	
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
		do {
		Scanner sc = new Scanner(System.in);
		Insert_Using_Scanner i = new Insert_Using_Scanner();
		
		
		System.out.println("Enter rollno ");
		int rollno = sc.nextInt();
		
//		System.out.println("Enter name ");
//		String name = sc.next();
		
		System.out.println("Enter marks ");
		int marks = sc.nextInt();
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root", "Hkartik579@");
		
		String data = i.update(rollno,marks);
		
		Statement statement = con.createStatement();
		
		int execute = statement.executeUpdate(data);
		
		if(execute==1)
		{
			System.out.println("Data added Sucessfully");
//			break;
		}
		else
		{
			System.out.println("Data not added");
		}
		}
		while(true);
	}

}
