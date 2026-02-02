package com.neotech.db.lesson05;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

public class HW_Lesson05 {

//	Homework 1:
//        Connect to classicmodels database
//        Execute a query to get all information of customer with id 124
//        Get the resultset metadata
//        Print the number of columns
//        Get all the column names and store them in an arraylist
//        Print the Arraylist

	public static String dbUsername = "user1";
	public static String dbPassword = "Neotech@123";
	public static String dbUrl = "jdbc:mysql://147.182.216.34:3306/classicmodels";
	
	@Test
	public void getResults() throws SQLException {

		Connection con = DriverManager.getConnection(dbUrl, dbUsername, dbPassword);
		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("Select * From customers WHERE customerNumber = 124");

		// MetaData of our resultset
		ResultSetMetaData rsMetaData = rs.getMetaData();

		int columnCount = rsMetaData.getColumnCount();
		System.out.println("Column count: " + columnCount);

		// Create an array list to keep the column names
		List<String> columnNames = new ArrayList<>();

		// Loop over the result set metadata and add each column name into columnNames List
		for (int i = 1; i <= columnCount; i++) {

			columnNames.add(rsMetaData.getColumnName(i));

		}

		System.out.println(columnNames);
		
		// lets print the customer name and phone number
		while(rs.next()) {
			System.out.println(rs.getString("customerName") + " " + rs.getString("phone"));
		}

		rs.close();
		st.close();
		con.close();

	}

}
