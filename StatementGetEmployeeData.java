package com.abhi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementGetEmployeeData {
	
	public static void main(String[] args) throws SQLException {
	
			String url = "jdbc:oracle:thin:@localhost:1521:xe";
			String username = "abhishek";
			String password = "abhi";
			
		
		
		Connection con = DriverManager.getConnection(url, username, password);
		
		Statement st = con.createStatement();
		
		ResultSet rs = st.executeQuery("SELECT * FROM EMPLOYEE WHERE ID = 2");
		
		while(rs.next()) 
		{
			IO.println(rs.getInt("id")+" "+ rs.getString("name"));
		}
	
				
	st.close();
	con.close();
	}

}
