package dataaccess;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = 
    "jdbc:sqlserver://localhost\\\\SQLEXPRESS;databaseName=football;" 
    + "integratedSecurity=true;encrypt=true;trustServerCertificate=true";

    public static Connection get() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
