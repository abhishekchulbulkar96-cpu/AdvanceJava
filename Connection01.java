package com.abhi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class Connection01 {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
			
		String cource= """
				CREATE TABLE cource(
				id NUMBER(4) PRIMARY KEY,
				name VARCHAR(20),
				fees NUMBER(8,2)
				
				)
				""";
		//Loading the driver
		Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver is loaded");
		
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","practice","abhi");
		
		System.out.println("Connection is established");
		
		IO.println("Con : "+con);
	
	//	Statement stmt = con.createStatement();
		
		PreparedStatement stmt =con.prepareStatement(cource);
		/*
		//user schema
	stmt.execute("ALTER SESSION SET \"_ORACLE_SCRIPT\" = true");
	stmt.execute("CREATE USER practice IDENTIFIED BY abhi");
	stmt.execute("GRANT connect, resource, unlimited tablespace to practice");
	System.out.println("User is created and DBA permissions are granted");
	*/
	
	//stmt.execute(cource);
	System.out.println("Course table is created");
	
		
		con.close();
		stmt.close();
	}

}
