package com.abhi;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

public class InsrtDataIntoEmployee {
	
	public static void main(String[] args) throws SQLException {
		
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","practice","abhi");
		
		String insert = "INSERT INTO cource VALUES(9,'ABHI',5656.2)";
	//Statement stmt = con.createStatement();
	
		PreparedStatement stmt = con.prepareStatement(insert);
		
			int row = stmt.executeUpdate();
			
	IO.println("Data inserted"+row);
		
	}

}
