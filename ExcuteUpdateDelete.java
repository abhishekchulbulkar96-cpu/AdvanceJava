package com.abhi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ExcuteUpdateDelete {
	
	public static void main(String[] args) throws SQLException {
		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String username = "abhishek";
		String password = "abhi";
		
	
	
	Connection con = DriverManager.getConnection(url, username, password);
	
	String query = "DELETE FROM EMPLOYEE WHERE ID = ?";
	
	PreparedStatement stmt = con.prepareStatement(query);
	int id = Integer.parseInt(IO.readln("Enter the id if you wanted to delete"));
	
	stmt.setInt(1, id);
	
	int row = stmt.executeUpdate();
	
	IO.println("Delete the row ...which have id : "+id);
	}

}
