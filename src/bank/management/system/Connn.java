package bank.management.system;

import java.sql.*;

public class Connn {
    Connection c;
    Statement s;

    public Connn() {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection to the database
            c = DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem", "root", "1234");

            // Create a statement object to execute queries
            s = c.createStatement();

        } catch (Exception e) {
            System.out.println("Database connection failed: " + e);
        }
    }
}
