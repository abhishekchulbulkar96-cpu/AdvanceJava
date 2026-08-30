package com.abhi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementDemo1 {
	public static void main(String[] args) throws ClassNotFoundException,SQLException {
		
		//Class.forName("oracle.jdbc.driver.OracleDriver");
		System.out.println("Driver is loaded");
		
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","abhishek","abhi");
		IO.println("Established connection");
		
		Statement stmt = con.createStatement();
		
		ResultSet rs = stmt.executeQuery("SELECT * FROM EMPLOYEE");
		
		while(rs.next()) 
		{
			IO.print(rs.getInt("id"));
			IO.println(rs.getString("name")+"   "+rs.getString("name")+"   "+rs.getDouble("salary")+"  ");
			
		}
		

		
		
	}

}
