package org.example.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnector {

    private static final DbConnector _instance = new DbConnector();

    private static final String _url =
            "jdbc:mysql://localhost:3306/versandhandel";
    private static final String _user = "root";
    private static final String _password = "";

    private DbConnector() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(_url, _user, _password);
    }
}