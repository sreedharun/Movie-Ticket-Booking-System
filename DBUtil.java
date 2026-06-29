package com.wipro.movie.util;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {
	private static String url="jdbc:oracle:thin:@localhost:1521:xe";
	private static String user="jdbcproject";
	private static String pass="sree";
	public static Connection getDBConnection() throws SQLException {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		}catch(ClassNotFoundException e) {
			System.out.println("JDBC Driver not found");
		}
		return DriverManager.getConnection(url,user,pass);
	}
}
