package com.neotech.db.lesson06;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.Test;

import com.neotech.utils.ConfigsReader;
import com.neotech.utils.Constants;

public class StoringData {

	@Test
	public void getAndStoreDataBasics() throws SQLException {

		ConfigsReader.readProperties(Constants.CONFIGURATION_FILEPATH);

		Connection con = DriverManager.getConnection(ConfigsReader.getProperty("dbURL"),
				ConfigsReader.getProperty("dbUsername"), ConfigsReader.getProperty("dbPassword"));

		System.out.println("Connection successfully");

		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("SELECT employeeNumber, lastName, firstName, email FROM employees Limit 5");

		// Lets convert this resultset into a List<Map<String, String>> object
		List<Map<String, String>> listOfMaps = new ArrayList<>();
		Map<String, String> user;

		while (rs.next()) {

			// keep the order exactly -> linkedHashMap
			user = new LinkedHashMap<>();

			user.put("Employee number", rs.getString("employeeNumber"));
			user.put("Last name", rs.getString("lastName"));
			user.put("First name", rs.getString("firstName"));
			user.put("Email", rs.getString("email"));

			listOfMaps.add(user);

		}

		System.out.println(listOfMaps);

		st.close();
		rs.close();
		con.close();
	}

	// Lets Enhanced this code

	@Test
	public void getAndStoreData() throws SQLException {

		ConfigsReader.readProperties(Constants.CONFIGURATION_FILEPATH);

		Connection con = DriverManager.getConnection(ConfigsReader.getProperty("dbURL"),
				ConfigsReader.getProperty("dbUsername"), ConfigsReader.getProperty("dbPassword"));

		Statement st = con.createStatement();
		ResultSet rs = st.executeQuery("SELECT employeeNumber, lastName, firstName, email FROM employees Limit 5");

		ResultSetMetaData rsMetaData = rs.getMetaData();

		int columnCount = rsMetaData.getColumnCount();

		// lets convert this resultset into a List<Map<String, String>> object

		List<Map<String, String>> listOfMaps = new ArrayList<>();
		Map<String, String> user;

		while (rs.next()) {
			user = new LinkedHashMap<>();

			for (int i = 1; i <= columnCount; i++) {

				user.put(rsMetaData.getColumnName(i), rs.getString(i));

			}

			listOfMaps.add(user);
		}

		System.out.println(listOfMaps);

		rs.close();
		st.close();
		con.close();
	}

}
