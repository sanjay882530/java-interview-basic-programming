package com.example.java;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCConnectionTest {

    public static void main(String[] args) {
        String dbUser = "root";
        String dbPassword = "root";
        String dbUrl = "jdbc:mysql://localhost:3306/employee";
        String sql = "SELECT emp_id, emp_name, department, salary FROM Employee ORDER BY salary DESC LIMIT 10";

        try (
            Connection con = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)
        ) {
            System.out.println("Connection established successfully...");

            while (rs.next()) {
                System.out.println(rs.getInt("emp_Id") +"   "+rs.getString("emp_name")+"        "+ rs.getString("department")+"       "+rs.getDouble("Salary"));
               
            }

        } catch (SQLException se) {
            se.printStackTrace();
        }
    }
}
