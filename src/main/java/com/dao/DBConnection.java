package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

	private static String url = "jdbc:postgresql://localhost:5432/contactus_db";
	private static String username = "postgres";
	private static String password = "6001";

	public static Connection getConnection() {

		Connection con = null;

		try {

			Class.forName("org.postgresql.Driver");

			con = DriverManager.getConnection(url, username, password);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return con;
	}
}