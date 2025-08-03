
package com.tech.blog.helper;

import java.sql.*;
public class ConnectionProvider {
    private static Connection con;
    public static Connection getConnection() {
    try {
        if (con == null || con.isClosed()) {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Try to read environment variables (for Railway)
            String dbUrl = System.getenv("DB_URL");
            String dbUser = System.getenv("DB_USER");
            String dbPass = System.getenv("DB_PASS");

            // Fallback to local settings if env vars are not found
            if (dbUrl == null || dbUrl.isEmpty()) {
                dbUrl = "jdbc:mysql://localhost:3306/techblog";
                dbUser = "root";
                dbPass = "756609";
            }

            con = DriverManager.getConnection(dbUrl, dbUser, dbPass);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return con;
}

}
