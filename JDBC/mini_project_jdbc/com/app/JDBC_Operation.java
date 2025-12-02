package com.app;

public class JDBC_Operation {

	public String create()
	{
		String create = "create table student(rollno int, name varchar(45), marks int)";
		return create;
	}
	
	public String insert()
	{
		String insert = "insert into student  values(101,'Akash',75),(102,'Baban',87),(103,'Gagan',91),(104,'Manoj',66),(105,'Vivek',79)";
		return insert;
	}
	
	public String update()
	{
		String update = "update student set name = 'Gopal' where name='Akash'";
		return update;
	}
	
	public String delete()
	{
		String delete = "delete from student";
		return delete;
	}
		
	public String drop()
	{
		String drop = "drop table student";
		return drop;
	}
}
