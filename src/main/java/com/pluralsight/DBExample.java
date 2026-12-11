package com.pluralsight;

import org.apache.commons.dbcp2.BasicDataSource;
import java.sql.*;

public class DBExample {
    public static void main(String[] args) {

        // Setup DataSource
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername("root");
        dataSource.setPassword("yearup26");

        // Query the database
        String sql = "SELECT ProductName, UnitPrice FROM Products";

        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("Database connected successfully!\n");

            while (rs.next()) {
                String productName = rs.getString("ProductName");
                double unitPrice = rs.getDouble("UnitPrice");

                System.out.printf("%s: $%.2f%n", productName, unitPrice);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
} class DBExample {
}
