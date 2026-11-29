

package com.vehicleservice.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DBConnection{
	
	
	
	private static final String Url ="jdbc:mysql://localhost:3306/TwoWheeler_service_db";
	
	private static final String User = "root";
	
	private static final String Pass = "root123";


	static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
	
	public static Connection getConnection() throws SQLException{
		
		return DriverManager.getConnection(Url,User,Pass);
	}
}