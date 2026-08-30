package com.abhi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ExecuteUpdateDemo1 {
	public static void main(String[] args) throws SQLException {
		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String username = "abhishek";
		String password = "abhi";
		
	
	
	Connection con = DriverManager.getConnection(url, username, password);
	
		String query= "UPDATE EMPLOYEE SET salary = ? WHERE ID = ?";
		

	PreparedStatement stmt = con.prepareStatement(query);
	stmt.setDouble(1, 123456.0);
	stmt.setInt(2, 10);
	
	int row = stmt.executeUpdate();
	IO.println(row);
	
	IO.println("Updated ....");
	
	
	
	}

}
