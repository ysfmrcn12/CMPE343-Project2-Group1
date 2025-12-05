package database;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class InitializeDatabase {
    
    public static void initialize() {
        try (Connection conn = ConnectDatabase.getConnection();
             Statement stmt = conn.createStatement()) {
            
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS contact_management");
                stmt.executeUpdate("USE contact_management");

                String usersTable = "CREATE TABLE IF NOT EXISTS users ("
                        + "user_id INT AUTO_INCREMENT PRIMARY KEY, "
                        + "username VARCHAR(50) UNIQUE NOT NULL, "
                        + "password_hash VARCHAR(255) NOT NULL, "
                        + "name VARCHAR(100) NOT NULL,"
                        + "surname VARCHAR(100) NOT NULL,"
                        + "role VARCHAR(50) NOT NULL,"
                        + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,"
                        + "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP"
                        + ")";
                stmt.executeUpdate(usersTable);

                String contactsTable = "CREATE TABLE IF NOT EXISTS contacts ("
                        + "contact_id INT AUTO_INCREMENT PRIMARY KEY, "
                        + "first_name VARCHAR(100) NOT NULL, "
                        + "middle_name VARCHAR(100), "
                        + "last_name VARCHAR(100) NOT NULL, "
                        + "nickname VARCHAR(100), "
                        + "phone_primary VARCHAR(20) NOT NULL, "
                        + "phone_secondary VARCHAR(20), "
                        + "email VARCHAR(100) NOT NULL, "
                        + "linkedin_url VARCHAR(255), "
                        + "birth_date DATE, "
                        + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP, "
                        + "updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP "
                        + ")";
                stmt.executeUpdate(contactsTable);

                System.out.println("Database and tables initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Database initialization failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
