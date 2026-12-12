
package com.sasi.sms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        String url = System.getenv("MYSQL_URL");
        String username = System.getenv("MYSQL_USER");
        String password = System.getenv("MYSQL_PASSWORD");

        if (url == null || username == null || password == null) {
            throw new SQLException(
                "Database environment variables are missing."
            );
        }

        return DriverManager.getConnection(url, username, password);
    }
}
