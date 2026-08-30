package com.abhi;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import java.sql.SQLException;

public class ExecuteUpdateInsert{
	
	public static void main(String[] args)throws SQLException {
		
		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String username = "abhishek";
		String password = "abhi";
		Connection con = DriverManager.getConnection(url, username, password);
		
	//	char want = IO.readln("do you want to inset the data y/N").charAt(0);
		
		
		DatabaseMetaData metadata = con.getMetaData(); //its gives the metadata about the database 
		
		IO.println(metadata.getDatabaseProductName()); //name oracle
		IO.println(metadata.getDatabaseProductVersion());  //version 21.3.0.0.0
		IO.println(metadata.getDatabaseMajorVersion());  //edition 21
		
		String query = "INSERT INTO EMPLOYEE(ID,NAME,SALARY,DEPARTMENT,GENDER)VALUES(?,?,?,?,?)";
		
		
		PreparedStatement stmt = con.prepareStatement(query);
		
		
		
		
		
		int id = Integer.parseInt(IO.readln("Enter the id "));
		String name = IO.readln("Enter the Empoyee name ");
		double salary = Double.parseDouble(IO.readln("Enter the salary"));
		String department = IO.readln("Enter the departemenet");
		String gender = IO.readln("Enter the gender of emploeyee");
	
		stmt.setInt(1, id);
		stmt.setString(2, name);
		stmt.setDouble(3, salary);
		stmt.setString(4, department);
		stmt.setString(5, gender);
		
		int row = stmt.executeUpdate();
		
		IO.println(row);
		IO.println("Employee data Inserted..");
		
		con.getAutoCommit();
		//con.setAutoCommit(false); auto commited 
		
		//con.commit();//completey permenet commit
		
		//con.rollback();//undone
		
		stmt.close();
		con.close();
		
		
	}

}
