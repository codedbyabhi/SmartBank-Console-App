package com.smartbank.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	static String driver = "oracle.jdbc.OracleDriver";
	static String dbUrl = "jdbc:oracle:thin:@localhost:1521:FREE";
	static String dbUname = "ghost";
	static String dbPwd = "your_password";

	public Connection getCon() {

		Connection con = null;
		try {
			Class.forName(driver);
			con = DriverManager.getConnection(dbUrl, dbUname, dbPwd);

		} catch (Exception e) {
			e.printStackTrace();

		}
		return con;
	}
}