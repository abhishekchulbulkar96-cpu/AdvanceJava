package com.abhi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class deleteQuery2 {
	public static void main(String[] args)throws SQLException {
		
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","abhishek","abhi");
		
		String delete = "DELETE FROM employee WHERE ID = ?";
		
		
		
		PreparedStatement stmt = con.prepareStatement(delete);
		stmt.setInt(1, 2);
		
		int row = stmt.executeUpdate();
		
		IO.println(row);
	}

}
