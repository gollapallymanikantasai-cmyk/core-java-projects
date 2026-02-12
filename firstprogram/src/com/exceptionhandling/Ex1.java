package com.exceptionhandling;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ex1 {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		Connection con = null;
		Statement st = null;
		ResultSet rs = null;
		

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("successfully loaded");

			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mani", "root", "root");
			System.out.println("connected to database");

			st = con.createStatement();
			
            String query="update ss set name='krishna'where id=2";
            int s=st.executeUpdate(query);
			rs = st.executeQuery("select * from ss");

			while (rs.next()) {
				System.out.println("ID: " + rs.getInt(1));
				System.out.println("NAME: " + rs.getString(2));
				System.out.println("***************************");
			}
		}finally {
			rs.close();
			st.close();
			con.close();
		}
		

	}

}
