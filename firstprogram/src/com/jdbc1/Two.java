package com.jdbc1;

import java.sql.*;
import java.util.Scanner;

public class Two {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/mani";
        String user = "root";
        String pass = "root";

        try (
            Scanner sc = new Scanner(System.in);
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO ss VALUES (?, ?)"
            )
        ) {

            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("Enter 10 records:");

            for (int i = 1; i <= 10; i++) {
                System.out.println("Enter name for id " + i + ":");
                String name = sc.next();

                ps.setInt(1, i);
                ps.setString(2, name);

                ps.executeUpdate();
            }

            System.out.println("Data inserted successfully!\n");

            // Fetching data
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM ss");

            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
