package com.neotech.db.lesson05;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCDemo1 {

	public static String dbUsername = "user1";
	public static String dbPassword = "Neotech@123";

	/*
	 * HostName: 147.182.216.34 Port: 3306 DB Name: LibraryMgmt UserName:user1
	 * Password: Neotech@123
	 */

	// DB URL Format : jdbc:jdbctype://ipaddress:portnumber/db_name
	public static String dbURL = "jdbc:mysql://147.182.216.34:3306/LibraryMgmt";

	public static void main(String[] args) throws SQLException {

		Connection con = DriverManager.getConnection(dbURL, dbUsername, dbPassword);

		System.out.println("Database connection is successfull");

		// Create a statement object
		Statement st = con.createStatement();

		// Execute the query
		ResultSet rs = st.executeQuery("Select * From book");

		System.out.println(rs.toString());

		// How can I get the values of this resultset?

		rs.next(); // go to the next element

		// get the value using the column name
		String bookName1 = rs.getString("BookName");
		System.out.println(bookName1);

		rs.next();
		String bookName2 = rs.getString("BookName");
		System.out.println(bookName2);

		// Getting the values using a loop

		while (rs.next()) {

			String bookName = rs.getObject("BookName").toString();
			System.out.println(bookName);
		}

		// Close the connection and other objects
		rs.close();
		st.close();
		con.close();

	}
}
