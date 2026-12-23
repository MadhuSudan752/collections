package com.studentmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Heirarchical {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		System.out.println("Main method started");

		Class.forName("com.mysql.cj.jdbc.Driver");

		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/madhu", "root", "725062");

		Statement st = con.createStatement();

		ResultSet rs = st.executeQuery("select * from dept");

		System.out.println("***********************************");

		while (rs.next()) {
			System.out.println();
			System.out.print(rs.getInt(1) + "|");
			System.out.print(rs.getString(2) + "|");
			System.out.print(rs.getString(3) + "|");
		}
		System.out.println();

		System.out.println("Main method ended");
	}

}
