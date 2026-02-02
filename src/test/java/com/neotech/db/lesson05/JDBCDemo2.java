package com.neotech.db.lesson05;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JDBCDemo2 {

	public static String dbUsername = "user1";
	public static String dbPassword = "Neotech@123";
	public static String dbURL = "jdbc:mysql://147.182.216.34:3306/LibraryMgmt";

	public static void main(String[] args) throws SQLException {

		// Retrieve all book category names from the bookCategory table
		// and store them in an ArrayList
		// then print the ArrayList

		Connection con = DriverManager.getConnection(dbURL, dbUsername, dbPassword);

		Statement st = con.createStatement();

		ResultSet rs = st.executeQuery("Select * From bookcategory");

		List<String> categoryNames = new ArrayList<>();

		while (rs.next()) {

			categoryNames.add(rs.getObject("BookCategoryName").toString());
		}

		System.out.println(categoryNames);

		for (String category : categoryNames) {

			System.out.print(category + " ");
		}

		rs.close();
		st.close();
		con.close();

	}

}
