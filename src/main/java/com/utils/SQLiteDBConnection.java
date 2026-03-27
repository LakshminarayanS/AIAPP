package com.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLiteDBConnection {

	private static final String DB_PATH = "C:/path/to/sample-database.db"; // Need to replace actual .db Path
	private static final String DB_URL = "jdbc:sqlite:" + DB_PATH;

	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(DB_URL);
	}

}
