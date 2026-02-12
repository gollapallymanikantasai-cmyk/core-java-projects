package com.exceptionhandling;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ex5 {
	

	public static void main(String[] args) throws ClassNotFoundException, SQLException{
		Connection con = null;
		Statement st = null;
		ResultSet rs = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mani","root","root");
			 st=con.createStatement();
			 rs=st.executeQuery("select * from emp");
			while(rs.next()) {
				System.out.println(rs.getInt(1));
				System.out.println(rs.getString(2));
			}

		}finally {
			System.out.println("finished");
		}

	}
}
