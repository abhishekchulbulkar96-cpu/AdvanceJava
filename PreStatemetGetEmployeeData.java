package com.abhi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreStatemetGetEmployeeData {
	
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		
		Class.forName("oracle.jdbc.driver.OracleDriver");
				System.out.println("Driver is loaded");
		
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","abhishek","abhi");
			
		String query = "SELECT * FROM EMPLOYEE WHERE ID =?";
		
		PreparedStatement stmt = con.prepareStatement(query);
		int id = Integer.parseInt(IO.readln("Enter the id "));
		
		
		stmt.setInt(1, id);
		
		ResultSet rs = stmt.executeQuery();
		
		while(rs.next()) 
		{
			IO.println(rs.getInt("id")+" "+ rs.getString("name"));
		}
		
		stmt.close();
		con.close();
	}		
	

}
