package com.app.client;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

import com.app.JDBC_Operation;

public class Test {

public static void main(String[] args) throws ClassNotFoundException, SQLException {
		
	do
	{
		
	Scanner sc = new Scanner(System.in);
	
	System.out.println("1.Create Table \n2.Insert Data \n3.Update Data \n4.Delete Data \n5.Drop Table \n");
	System.out.print("Enter : ");
	int choise = sc.nextInt();
	
	
	JDBC_Operation operation = new JDBC_Operation();
		
	Class.forName("com.mysql.cj.jdbc.Driver");
	
	Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/JDBC", "root", "Hkartik579@");
	
	Statement statement = con.createStatement();
	
	String sql = "";
	
	switch(choise)
	{
	case 1 : 
		sql=operation.create();
		break;
		
	case 2 : 
		sql=operation.insert();
		break;
		
	case 3 :
		sql=operation.update();
		break;
		
	case 4 :
		sql=operation.delete();
		break;
		
	case 5 : 
		sql=operation.drop();
		break;
		
	default : System.out.println("Invalid Input");	
	}
	
	boolean execute = statement.execute(sql);

	if(execute=true)
	{
		System.out.println("Operation Perfom Sucessfully");
	}
	else
	{
		System.out.println("No Operation Perform Sucessfully");
	}
	System.out.println();
	}while(true);
	}
}
