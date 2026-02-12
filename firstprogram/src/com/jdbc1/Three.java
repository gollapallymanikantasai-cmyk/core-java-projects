package com.jdbc1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Three {

	public static void main(String[] args) {
		
		try {
			Scanner sc=new Scanner(System.in);
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/mani","root","root");
			PreparedStatement ps=c.prepareStatement("insert into ss(name,city) values(?,?)");
			int n=0;
			int total_rows=0;
			System.out.println("enter a number that should be entered into the database: ");
			int limit=sc.nextInt();
			for(int i=1;i<=limit;i++) {
				System.out.println("enter  name:");
				String s=sc.next();
				System.out.println("enter city");
				String city=sc.next();
				ps.setString(1,s);
				ps.setString(2, city);
				n=ps.executeUpdate();
				total_rows+=n;
				
			}
			if(n>=1) {
				System.out.println(total_rows+" rows affected");
			}
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}
